package com.acme.api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.MockitoAnnotations;
import org.mockito.quality.Strictness;
import org.springframework.http.ResponseEntity;

import jakarta.servlet.http.HttpServletRequest;
import java.security.Principal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Migration targets in this test:
 *  - JUnit 4 (@RunWith, @BeforeEach, @Test, Assert.*) → JUnit 5 (@ExtendWith, @BeforeEach, Assertions.*)
 *  - MockitoJUnitRunner → MockitoExtension
 *  - jakarta.servlet.http.HttpServletRequest import
 *  - maven-surefire-plugin 2.x → 3.x (pom.xml)
 */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class OrderControllerTest {

    @Mock
    private OrderService orderService;

    @Mock
    private HttpServletRequest request;

    @Mock
    private Principal principal;

    @InjectMocks
    private OrderController controller;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        when(request.getUserPrincipal()).thenReturn(() -> "alice");

    }

    @Test
    public void listOrders_returnsOkWithUserOrders() {
        List<OrderController.OrderDto> orders = List.of(
                new OrderController.OrderDto(1L, "alice", "book", 2)
        );
        when(orderService.findByUser("alice")).thenReturn(orders);

        ResponseEntity<List<OrderController.OrderDto>> response = controller.listOrders(request);

        assertEquals(200, response.getStatusCode().value());
        assertEquals(1, response.getBody().size());
    }

    @Test
    public void createOrder_returns201() {
        OrderController.CreateOrderRequest req = new OrderController.CreateOrderRequest("pen", 3);
        OrderController.OrderDto dto = new OrderController.OrderDto(2L, "alice", "pen", 3);
        when(orderService.create(req, "alice")).thenReturn(dto);

        ResponseEntity<OrderController.OrderDto> response = controller.createOrder(req, request);

        assertEquals(201, response.getStatusCode().value());
        assertNotNull(response.getBody());
    }

    @Test
    public void getOrder_notFound_returns404() {
        when(orderService.findById(99L)).thenReturn(Optional.empty());

        ResponseEntity<OrderController.OrderDto> response = controller.getOrder(99L);

        assertEquals(404, response.getStatusCode().value());
    }
}
