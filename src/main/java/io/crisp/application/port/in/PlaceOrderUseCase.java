package io.crisp.application.port.in;

import io.crisp.domain.order.Order;

public interface PlaceOrderUseCase {
    void addToOrder(String recipeName, int quantity);

    Order confirmOrder();

    Order cancelOrder();

    Order viewOrder();
}
