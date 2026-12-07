package io.crisp.strategy.display;

import io.crisp.domain.order.Order;

@FunctionalInterface
public interface OrderDisplayStrategy {
    /**
     * @param order Order to be printed.
     * @return Textual, human-readable Order representation.
     */
    String display(Order order);
}