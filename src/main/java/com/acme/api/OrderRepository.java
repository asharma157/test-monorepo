package com.acme.api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<OrderService.Order, Long> {
    List<OrderService.Order> findByUser(String user);
}
