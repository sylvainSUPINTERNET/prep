package com.prep.bank.repositories;

import com.prep.bank.entities.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {

    @Query(value = "SELECT * FROM users WHERE id = ?1 FOR UPDATE", nativeQuery = true)

    User findByIdAndLock(Long id);
}

