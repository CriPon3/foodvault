package io.crisp.presentation.command.order;

import io.crisp.application.port.in.PlaceOrderUseCase;
import io.crisp.domain.order.Order;
import io.crisp.presentation.ConsoleFormatter;
import io.crisp.presentation.command.ConsoleCommandHandler;
import io.crisp.strategy.display.SimpleOrderDisplay;

import static java.lang.IO.println;

public class ViewOrderCommand implements ConsoleCommandHandler {
    private final PlaceOrderUseCase service;

    public ViewOrderCommand(PlaceOrderUseCase service) {
        this.service = service;
    }

    @Override
    public String command() {
        return "view-order";
    }

    @Override
    public void execute(String[] args) {
        Order order = service.viewOrder();

        if (order.getItems().isEmpty()) {
            println(new ConsoleFormatter().formatInfo("Your order is empty."));
            return;
        }

        println(new SimpleOrderDisplay().display(order));
    }
}
