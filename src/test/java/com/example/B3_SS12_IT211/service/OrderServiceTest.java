package com.example.B3_SS12_IT211.service;

import com.example.B3_SS12_IT211.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @InjectMocks
    private OrderService orderService;

    private Order sampleOrder;

    @BeforeEach
    void setUp() {
        sampleOrder = Order.builder()
                .customerName("Customer A")
                .product("Product X")
                .quantity(5)
                .totalAmount(150.0)
                .build();
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        // Given
        orderService.addOrder(sampleOrder);

        // When
        List<Order> result = orderService.getAllOrders();

        // Then
        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
        assertEquals("Customer A", result.get(0).getCustomerName());
    }

    @Test
    void getOrderById_Found() {
        // Given
        Order savedOrder = orderService.addOrder(sampleOrder);
        Long id = savedOrder.getId();

        // When
        Order result = orderService.getOrderById(id);

        // Then
        assertNotNull(result);
        assertEquals(id, result.getId());
        assertEquals("Customer A", result.getCustomerName());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {
        // When & Then
        Exception exception = assertThrows(RuntimeException.class, () -> {
            orderService.getOrderById(999L);
        });
        assertTrue(exception.getMessage().contains("Order not found"));
    }

    @Test
    void addOrder_Success() {
        // When
        Order savedOrder = orderService.addOrder(sampleOrder);

        // Then
        assertNotNull(savedOrder);
        assertNotNull(savedOrder.getId());
        assertEquals("Customer A", savedOrder.getCustomerName());
        assertEquals(1, orderService.getAllOrders().size());
    }

    @Test
    void updateOrder_Success() {
        // Given
        Order savedOrder = orderService.addOrder(sampleOrder);
        Long id = savedOrder.getId();

        Order updateInfo = Order.builder()
                .customerName("Updated Customer")
                .product("Updated Product")
                .quantity(10)
                .totalAmount(300.0)
                .build();

        // When
        Order updatedOrder = orderService.updateOrder(id, updateInfo);

        // Then
        assertNotNull(updatedOrder);
        assertEquals(id, updatedOrder.getId());
        assertEquals("Updated Customer", updatedOrder.getCustomerName());
        assertEquals("Updated Product", updatedOrder.getProduct());
        assertEquals(10, updatedOrder.getQuantity());
        assertEquals(300.0, updatedOrder.getTotalAmount());
    }

    @Test
    void deleteOrder_RemovesElement() {
        // Given
        Order savedOrder = orderService.addOrder(sampleOrder);
        Long id = savedOrder.getId();
        assertEquals(1, orderService.getAllOrders().size());

        // When
        boolean deleted = orderService.deleteOrder(id);

        // Then
        assertTrue(deleted);
        assertEquals(0, orderService.getAllOrders().size());
    }
}
