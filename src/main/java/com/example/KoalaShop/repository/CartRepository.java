package com.example.KoalaShop.repository;

import com.example.KoalaShop.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {

    @Query("SELECT c FROM Cart c JOIN FETCH c.items WHERE c.user.id = :id ")
    Optional<Cart> findByUserId(@Param("id") Long id);
}
