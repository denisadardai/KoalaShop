package com.example.KoalaShop.repository;

import com.example.KoalaShop.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> , JpaSpecificationExecutor<Product> {

    @Query("SELECT p from Product p JOIN FETCH p.category WHERE p.id = :id")
    Optional<Product> findByIdWithCategory(long id);

}

