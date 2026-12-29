# Preparation entretien Senior Java - checkpoint

## Instructions de reprise

Lis ce document entierement puis reprends a la section **Point exact de reprise**.

- Repondre en francais, de facon concise et precise.
- Agir comme mentor : je code moi-meme sauf demande explicite.
- Poser les questions une par une comme en entretien.
- Corriger mon raisonnement et mon vocabulaire technique.
- Relier la theorie au projet existant.
- Inspecter le code avant d'affirmer qu'il fonctionne.
- Ne pas refaire les sujets valides, sauf sous forme de quiz rapide.
- Eviter la surarchitecture : expliquer quand un pattern est utile ou inutile.

## Contexte et calendrier

Je prepare un entretien Senior Java chez Euronext mercredi apres-midi.
J'ai egalement un entretien Tech Culture chez Mistral lundi.
Je suis en CDI chez Capgemini : l'objectif est de progresser serieusement sans faire de cet entretien un enjeu vital.

Temps restant : lundi et mardi en journees completes. Faire aussi du LeetCode cible chaque jour.

## Projet

```text
D:\Dev\workspace\distributed-bank\demo
```

Stack : Java 25, Spring Boot 4.2.1, Gradle, PostgreSQL 17, Spring Data JPA, Flyway, Resilience4j, Actuator, Testcontainers et Docker Compose.

## Etat fonctionnel

Le projet implemente un transfert entre deux comptes :

- validation du montant et interdiction de s'envoyer de l'argent a soi-meme ;
- verrouillage pessimiste des deux comptes ;
- verification du solde ;
- debit et credit dans une meme transaction ;
- creation de deux evenements d'historique `DEBIT` et `CREDIT` ;
- UUID metier commun pour relier les deux evenements.

Repository actuel :

```java
@Lock(LockModeType.PESSIMISTIC_WRITE)
@Query("""
    SELECT a
    FROM Account a
    WHERE a.id IN :accountIds
    ORDER BY a.id
""")
List<Account> findAllByIdsAndLock(...);
```

L'ordre des IDs evite le deadlock classique entre `A -> B` et `B -> A`.

L'idempotency key existe dans la signature mais son stockage et son traitement restent incomplets. L'outbox a ete etudie mais n'est pas encore implemente.

## Resilience4j

La `TransferFacade` possede actuellement un `@RateLimiter` et un Bulkhead semaphore.

Notions couvertes : Bulkhead, Rate Limiter, Retry, exponential backoff, jitter, Circuit Breaker (`CLOSED`, `OPEN`, `HALF_OPEN`), fallback et idempotence. Les protections doivent etre placees avant l'ouverture de la transaction.

## Notification et patterns

Architecture :

```text
NotificationController
-> NotificationFacade
-> NotificationStrategyFactory
-> NotificationStrategy
-> SendEmail
-> adapter fournisseur
```

Patterns couverts : Facade, Strategy, Factory/Resolver, Adapter, Builder, Observer, Proxy/AOP et Command.

Spring injecte automatiquement `Map<String, NotificationStrategy>` avec les noms de beans `EMAIL`, `SMS` et `PUSH_NOTIFICATION`. La factory selectionne avec :

```java
strategies.get(command.channel().name());
```

Le port email est :

```java
public interface SendEmail {
    void sendEmail(String to, String subject, String body);
}
```

Il existe `SendEmailSESAdapter` et `SendEmailTwilioAdapter`. La strategie email utilise actuellement `@Qualifier("SES_ADAPTER")`.

Distinctions retenues :

- Strategy = comportement interchangeable ;
- Factory = selection ou creation de l'implementation ;
- Adapter = traduction du contrat interne vers un SDK externe ;
- Facade = point d'entree simple et orchestration.

## Spring AOP et transactions

Notions couvertes :

- aspect = comportement transversal ; proxy = mecanisme d'interception ;
- `@Transactional`, `@Async`, `@Retry` et `@Bulkhead` fonctionnent via proxy ;
- `this.method()` contourne le proxy ;
- les annotations AOP d'une methode appelee par self-invocation ne sont pas reevaluees ;
- `REQUIRED` rejoint la transaction existante ;
- `REQUIRES_NEW` suspend la transaction externe et ouvre une transaction independante ;
- une transaction Spring est associee au thread ;
- `RuntimeException` provoque un rollback par defaut ;
- `flush()` execute/synchronise les requetes SQL sans commit ;
- le dirty checking met a jour les entites managed ;
- `save()` est inutile apres modification d'une entite deja managed.

Niveaux d'isolation vus : `READ_UNCOMMITTED`, `READ_COMMITTED`, `REPEATABLE_READ`, `SERIALIZABLE`. La difference entre isolation, verrou pessimiste et update atomique conditionnel est comprise.

## JPA et cache

Notions couvertes : persistence context, entites transient/managed/detached/removed, dirty checking, flush/commit, N+1, `LAZY`/`EAGER`, `JOIN FETCH`, `@EntityGraph`, pagination, cache JPA niveau 1/2, Spring Cache, `@Cacheable`, `@CachePut`, `@CacheEvict` et branchement Redis via `RedisCacheManager`.

Ne jamais utiliser un solde en cache comme source de verite pour autoriser un debit.

## Concurrence Java

Notions couvertes et questionnees :

- singleton Spring et requetes concurrentes ;
- limite de `synchronized` a une seule JVM ;
- locks independants entre replicas Kubernetes ;
- verrous pessimiste et optimiste avec `@Version` ;
- deadlock et ordre deterministe des locks ;
- `volatile` = visibilite, pas atomicite de `counter++` ;
- `AtomicInteger` et CAS ;
- `ConcurrentHashMap` et `computeIfAbsent` ;
- `synchronized` vs `ReentrantLock` ;
- `Semaphore` et Bulkhead ;
- `CountDownLatch` et `CyclicBarrier` ;
- `ThreadLocal` et nettoyage avec `remove()` ;
- thread pools bornes et backpressure ;
- virtual threads ;
- `CompletableFuture` ;
- `thenApply` vs `thenCompose` ;
- `exceptionally`, `handle`, `whenComplete` ;
- risque du `ForkJoinPool.commonPool()` pour les I/O bloquantes.

## Async

Le cours est fait mais `@Async` n'est pas implemente dans le projet.

A retenir :

- l'appel doit traverser un proxy ;
- `this.asyncMethod()` ne devient pas asynchrone ;
- la transaction de l'appelant n'est pas propagee au worker ;
- `@Async @Transactional` ouvre une nouvelle transaction dans le worker ;
- `Future.get()` rebloque le thread et conserve sa transaction ouverte ;
- cela peut creer un deadlock si le worker attend un verrou detenu par l'appelant ;
- il faut un executor explicite, une queue bornee et une rejection policy ;
- `@Async` n'est pas durable : pour une garantie forte, utiliser outbox + broker.

## Charge mesuree

Artillery : 200 utilisateurs virtuels, 10 requetes chacun, 2 000 transferts reussis, environ 371 requetes/s et p99 autour de 518 ms.

Loi de Little :

```text
concurrence = debit * duree moyenne
debit = concurrence / duree moyenne
```

## Docker

Le Compose actuel contient PostgreSQL, pgAdmin, des volumes et un healthcheck PostgreSQL. L'application Spring n'est pas encore dans Compose et aucun Dockerfile multi-stage n'est finalise.

Configuration a rendre parametrable :

```yaml
spring:
  datasource:
    url: ${DB_URL:jdbc:postgresql://localhost:5433/bank}
    username: ${DB_USERNAME:bank}
    password: ${DB_PASSWORD:bank}
```

Depuis un conteneur Compose, utiliser `jdbc:postgresql://postgres:5432/bank`, pas `localhost:5433`.

## Point exact de reprise

Nous commencions Kubernetes.

Outils controles : `kubectl` installe ; Helm non detecte initialement ; Kind et Minikube absents ; Docker Desktop ne tournait pas au moment du controle.

Architecture tout juste introduite :

```text
Deployment -> ReplicaSet -> Pod -> conteneur
Service -> selection des Pods par labels
```

Control plane vu : API Server, etcd, Scheduler et Controller Manager. Cote node : kubelet, container runtime et CNI.

Un Chart Helm a ete evoque avec :

```bash
helm create helm/bank-api
```

Mais aucun `Chart.yaml` n'etait visible dans le repository lors du dernier controle.

Reprendre en pratique, dans cet ordre :

1. Deployment, ReplicaSet et Pods ;
2. Service ClusterIP et labels/selectors ;
3. ConfigMap et Secret ;
4. readiness, liveness et startup probes ;
5. requests/limits ;
6. replicas, rolling update et rollback ;
7. HPA ;
8. Ingress ;
9. stockage/persistance ;
10. Helm : `Chart.yaml`, `values.yaml`, templates, `helm lint`, `helm template`, `helm upgrade --install` ;
11. Argo CD/GitOps : Git source de verite, sync, drift, rollback et promotion entre environnements.

Objectif : niveau developpeur senior capable de deployer, configurer et diagnostiquer, pas administrateur Kubernetes.

## System design apres l'infrastructure

Methode : clarification des besoins, contraintes fonctionnelles/non fonctionnelles, estimation de charge, API, modele de donnees, architecture globale, composants critiques, pannes/coherence/observabilite et compromis.

Sujets : transfert bancaire, paiement, notification service, rate limiter, URL shortener rapidement, cache distribue, Kafka, consumer groups, partitions, ordering, retries, DLQ, outbox, idempotence, garanties de livraison, CAP, quorum, replication et partitionnement.

## AWS

Je connais deja Lambda et Step Functions. Reviser surtout les choix :

- API Gateway vs ALB ;
- Lambda vs ECS vs EKS ;
- RDS/Aurora vs DynamoDB ;
- ElastiCache Redis ;
- SQS, SNS, EventBridge et MSK/Kafka ;
- S3 ;
- IAM, KMS et Secrets Manager ;
- CloudWatch/X-Ray ;
- VPC, subnets et security groups ;
- multi-AZ, autoscaling, DLQ et idempotence.

Exercice attendu : mapper le systeme bancaire sur AWS et justifier chaque choix.

## LeetCode cible

Faire lundi et mardi : HashMap/Set, two pointers, sliding window, stack, binary search, intervals, BFS/DFS et heap/top K.

Pour chaque exercice : solution naive, optimisation, complexites, cas limites et tests. Ne pas chercher a couvrir tous les algorithmes.

## Planning

### Lundi

- preparation culture Mistral ;
- Kubernetes, Helm et Argo ;
- system design bancaire ;
- AWS ;
- LeetCode HashMap/sliding window.

### Mardi

- simulation Java/Spring/concurrence ;
- SQL et indexation ;
- simulation complete de system design ;
- AWS/infra en questions-reponses ;
- LeetCode chronometre ;
- synthese finale.

## Evaluation actuelle

Points forts : comprehension des mecanismes Java/Spring, raisonnement concurrence/transactions, patterns rapidement assimiles, experience AWS et projet bancaire concret.

Points a renforcer : vocabulaire technique exact, structure des reponses, system design oral, Kubernetes/Helm/Argo, SQL/indexation et algorithmes chronometres.

**Demarrer la prochaine session directement par Kubernetes pratique, sans refaire les cours deja couverts.**
