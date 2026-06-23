package com.acme.api;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Migration targets:
 *  - jakarta.persistence  → jakarta.persistence
 *  - jakarta.transaction  → jakarta.transaction
 *  - Hibernate 5 @Entity behaviour differences under Hibernate 6
 *  - spring.jpa.properties.hibernate.dialect no longer required in SB3
 */
@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public OrderController.OrderDto create(OrderController.CreateOrderRequest req, String user) {
        Order order = new Order();
        order.setUser(user);
        order.setItem(req.getItem());
        order.setQuantity(req.getQuantity());
        Order saved = repository.save(order);
        return toDto(saved);
    }

    public List<OrderController.OrderDto> findByUser(String user) {
        return repository.findByUser(user).stream().map(this::toDto).collect(Collectors.toList());
    }

    public Optional<OrderController.OrderDto> findById(long id) {
        return repository.findById(id).map(this::toDto);
    }

    @Transactional
    public void cancel(long id) {
        repository.deleteById(id);
    }

    private OrderController.OrderDto toDto(Order o) {
        return new OrderController.OrderDto(o.getId(), o.getUser(), o.getItem(), o.getQuantity());
    }

    // ── JPA Entity (inline for minimal file count) ───────────────────────

    @Entity
    public static class Order {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private long id;

        private String user;
        private String item;
        private int quantity;

        public long getId()           { return id; }
        public String getUser()       { return user; }
        public void setUser(String u) { this.user = u; }
        public String getItem()       { return item; }
        public void setItem(String i) { this.item = i; }
        public int getQuantity()      { return quantity; }
        public void setQuantity(int q){ this.quantity = q; }
    }
}
