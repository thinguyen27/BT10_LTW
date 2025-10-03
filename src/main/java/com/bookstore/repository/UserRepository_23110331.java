package com.bookstore.repository;

import com.bookstore.model.User_23110331;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository_23110331 extends JpaRepository<User_23110331, Integer> {
    Optional<User_23110331> findByEmailAndPasswd(String email, String passwd);
}
