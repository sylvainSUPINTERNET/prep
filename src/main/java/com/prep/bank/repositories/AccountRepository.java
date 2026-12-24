package com.prep.bank.repositories;

import com.prep.bank.entities.Account;
import com.prep.bank.entities.Event;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface AccountRepository extends CrudRepository<Account, Long> {
    /*
    @Lock(LockModeType.PESSIMISTIC_WRITE) // add "FOR UPPDATE" to the query, so the row is locked for update and other queries will wait until the lock is released
    @Query("SELECT e FROM Account e WHERE e.id = :accountId")
    Account findByIdAndLock(Long accountId);
    */

    // // add "FOR UPPDATE" to the query, so the row is locked for update and other queries will wait until the lock is released
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
    SELECT a
    FROM Account a
    WHERE a.id IN :accountIds
    ORDER BY a.id
    """)
    List<Account> findAllByIdsAndLock(@Param("accountIds") Collection<Long> accountIds);
}
