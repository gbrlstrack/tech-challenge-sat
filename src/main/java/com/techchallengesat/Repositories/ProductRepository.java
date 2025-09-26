package com.techchallengesat.Repositories;

import com.techchallengesat.Models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
