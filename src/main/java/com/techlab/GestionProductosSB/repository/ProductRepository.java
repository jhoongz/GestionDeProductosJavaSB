package com.techlab.GestionProductosSB.repository;

import com.techlab.GestionProductosSB.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
