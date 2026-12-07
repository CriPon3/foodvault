package io.crisp.presentation.command.order;

import io.crisp.application.port.in.PlaceOrderUseCase;
import io.crisp.domain.order.Order;
import io.crisp.presentation.ConsoleFormatter;
import io.crisp.presentation.command.ConsoleCommandHandler;

import static java.lang.IO.println;

public class CancelOrderCommand implements ConsoleCommandHandler {
    private final PlaceOrderUseCase service;

    public CancelOrderCommand(PlaceOrderUseCase service) {
        this.service = service;
    }

    @Override
    public String command() {
        return "cancel-order";
    }

    @Override
    public void execute(String[] args) {
        try {
            println(new ConsoleFormatter().formatInfo("Order #%s was cancelled."
                                    .formatted(service.cancelOrder().getId())));
        } catch (IllegalStateException e) {
            println(e.getMessage());
        }
    }
}
