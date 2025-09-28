package com.example.MultipleDb.postgres.repository;

import com.example.MultipleDb.postgres.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product, Long> {
}
