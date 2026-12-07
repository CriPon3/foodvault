package io.crisp.strategy.display;

import io.crisp.domain.order.Order;
import io.crisp.domain.order.OrderItem;

import java.util.List;
import java.util.function.Consumer;

public class SimpleOrderDisplay implements OrderDisplayStrategy {
    @Override
    public String display(Order order) {
        List<OrderItem> items = order.getItems();
        StringBuilder sb = new StringBuilder();
        String line = "%dx %s ........ ";
        String bar = "- - - - - - - -";
        Consumer<OrderItem> itemPrinter = item -> sb
                .append(line.formatted(item.quantity(), item.recipe().getName()))
                .append(item.subtotal().format())
                .append("\n");

        sb.append("Order#").append(order.getId()).append("\n").append(bar).append("\n");
        items.forEach(itemPrinter);

        String total = "Total: " + order.total().format();
        sb.append("\n").append(bar).append("\n").append(total);

        return sb.toString();
    }
}