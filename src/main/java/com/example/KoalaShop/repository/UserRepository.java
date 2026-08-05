package com.example.KoalaShop.repository;

import com.example.KoalaShop.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // fetch roles together with the user to avoid LazyInitializationException when accessed outside a transaction
    @EntityGraph(attributePaths = {"roles"})
    Optional<User> findByEmail(String email);
}

