package io.crisp.domain.order;

import io.crisp.domain.Money;
import io.crisp.domain.Recipe;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Order {
    private final String id;
    private final List<OrderItem> items;
    private OrderStatus status = OrderStatus.OPEN;

    public Order(List<OrderItem> items) {
        this.id = UUID.randomUUID().toString();
        this.items = new ArrayList<>(Objects.requireNonNull(items));
    }

    public String getId() { return id; }

    public List<OrderItem> getItems() {
        return List.copyOf(items);
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void addItem(Recipe recipe, int quantity) {
        if (status != OrderStatus.OPEN) {
            throw new IllegalStateException("The order is not open anymore.");
        }

        OrderItem itemToAdd = new OrderItem(recipe, quantity);
        items.add(itemToAdd);
    }

    public void confirm() {
        if (!isOrderOpen()) {
            throw new IllegalStateException("The order cannot be confirmed.");
        }

        if (items.isEmpty()) {
            throw new IllegalStateException("Cannot confirm an empty order.");
        }

        status = OrderStatus.CONFIRMED;
    }

    public void cancel() {
        if (!isOrderOpen()) {
            throw new IllegalStateException("The order cannot be cancelled.");
        }

        status = OrderStatus.CANCELLED;
    }

    public Money total() {
        return items.stream()
                .map(OrderItem::subtotal)
                .reduce(Money.zero(), Money::plus);
    }

    private boolean isOrderOpen() {
        return status.equals(OrderStatus.OPEN);
    }
}