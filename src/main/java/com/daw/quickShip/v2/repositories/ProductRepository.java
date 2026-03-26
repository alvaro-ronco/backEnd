package com.daw.quickShip.v2.repositories;

import com.daw.quickShip.v2.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}