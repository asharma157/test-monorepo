package com.acme.api;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for order management.
 *
 * Migration targets:
 *  - jakarta.servlet  → jakarta.servlet
 *  - jakarta.validation → jakarta.validation
 *  - jakarta.ws.rs    → jakarta.ws.rs  (or remove if moving fully to Spring MVC)
 *  - WebSecurityConfigurerAdapter-style config (separate class)
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<OrderDto>> listOrders(HttpServletRequest request) {
        String user = request.getUserPrincipal().getName();
        return ResponseEntity.ok(orderService.findByUser(user));
    }

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<OrderDto> createOrder(
            @RequestBody @Valid CreateOrderRequest body,
            HttpServletRequest request) {

        OrderDto created = orderService.create(body, request.getUserPrincipal().getName());
        return ResponseEntity.status(201).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDto> getOrder(@PathVariable @Positive long id) {
        return orderService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> cancelOrder(@PathVariable @Positive long id) {
        orderService.cancel(id);
        return ResponseEntity.noContent().build();
    }

    // ── Inner DTOs (kept here for brevity) ──────────────────────────────

    public static class OrderDto {
        private long id;
        private String user;
        private String item;
        private int quantity;

        public OrderDto() {}

        public OrderDto(long id, String user, String item, int quantity) {
            this.id = id;
            this.user = user;
            this.item = item;
            this.quantity = quantity;
        }

        public long getId() { return id; }
        public void setId(long id) { this.id = id; }

        public String getUser() { return user; }
        public void setUser(String user) { this.user = user; }

        public String getItem() { return item; }
        public void setItem(String item) { this.item = item; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }

    public static class CreateOrderRequest {
        @NotBlank
        private String item;
        @Positive
        private int quantity;

        public CreateOrderRequest() {}

        public CreateOrderRequest(String item, int quantity) {
            this.item = item;
            this.quantity = quantity;
        }

        public String getItem() { return item; }
        public void setItem(String item) { this.item = item; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }
}
