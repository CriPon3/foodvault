package io.crisp.infrastructure.persistence;

import io.crisp.application.port.out.OrderRepository;
import io.crisp.domain.order.Order;

import java.util.*;

public class InMemoryOrderRepository implements OrderRepository {

    private final Map<String, Order> orders;

    public InMemoryOrderRepository() { this.orders = new HashMap<>(); }

    @Override
    public void save(Order order) {
        orders.put(Objects.requireNonNull(order.getId()), order);
    }

    @Override
    public Optional<Order> findById(String id) {
        return Optional.ofNullable(orders.get(id));
    }

    @Override
    public List<Order> findAll() {
        return List.copyOf(orders.values());
    }
}
