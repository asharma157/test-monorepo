package com.acme.api;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.http.ResponseEntity;

import javax.servlet.http.HttpServletRequest;
import java.security.Principal;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

/**
 * Migration targets in this test:
 *  - JUnit 4 (@RunWith, @Before, @Test, Assert.*) → JUnit 5 (@ExtendWith, @BeforeEach, Assertions.*)
 *  - MockitoJUnitRunner → MockitoExtension
 *  - javax.servlet.http.HttpServletRequest import
 *  - maven-surefire-plugin 2.x → 3.x (pom.xml)
 */
@RunWith(MockitoJUnitRunner.class)
public class OrderControllerTest {

    @Mock
    private OrderService orderService;

    @Mock
    private HttpServletRequest request;

    @Mock
    private Principal principal;

    @InjectMocks
    private OrderController controller;

    @Before
    public void setUp() {
        when(request.getUserPrincipal()).thenReturn(principal);
        when(principal.getName()).thenReturn("alice");
    }

    @Test
    public void listOrders_returnsOkWithUserOrders() {
        List<OrderController.OrderDto> orders = List.of(
                new OrderController.OrderDto(1L, "alice", "book", 2)
        );
        when(orderService.findByUser("alice")).thenReturn(orders);

        ResponseEntity<List<OrderController.OrderDto>> response = controller.listOrders(request);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
    }

    @Test
    public void createOrder_returns201() {
        OrderController.CreateOrderRequest req = new OrderController.CreateOrderRequest("pen", 3);
        OrderController.OrderDto dto = new OrderController.OrderDto(2L, "alice", "pen", 3);
        when(orderService.create(req, "alice")).thenReturn(dto);

        ResponseEntity<OrderController.OrderDto> response = controller.createOrder(req, request);

        assertEquals(201, response.getStatusCodeValue());
        assertNotNull(response.getBody());
    }

    @Test
    public void getOrder_notFound_returns404() {
        when(orderService.findById(99L)).thenReturn(Optional.empty());

        ResponseEntity<OrderController.OrderDto> response = controller.getOrder(99L);

        assertEquals(404, response.getStatusCodeValue());
    }
}
