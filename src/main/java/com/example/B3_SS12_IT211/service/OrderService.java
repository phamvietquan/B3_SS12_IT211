package com.example.B3_SS12_IT211.service;

import com.example.B3_SS12_IT211.model.Order;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {
    private final List<Order> orders = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    public Order getOrderById(Long id) {
        return orders.stream()
                .filter(order -> order.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + id));
    }

    public Order addOrder(Order order) {
        order.setId(idGenerator.getAndIncrement());
        orders.add(order);
        return order;
    }

    public Order updateOrder(Long id, Order orderDetails) {
        Order existingOrder = getOrderById(id);
        existingOrder.setCustomerName(orderDetails.getCustomerName());
        existingOrder.setProduct(orderDetails.getProduct());
        existingOrder.setQuantity(orderDetails.getQuantity());
        existingOrder.setTotalAmount(orderDetails.getTotalAmount());
        return existingOrder;
    }

    public boolean deleteOrder(Long id) {
        Order order = getOrderById(id);
        return orders.remove(order);
    }
}
