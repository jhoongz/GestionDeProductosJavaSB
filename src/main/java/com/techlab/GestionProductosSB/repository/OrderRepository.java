package com.techlab.GestionProductosSB.repository;

import com.techlab.GestionProductosSB.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {
}
