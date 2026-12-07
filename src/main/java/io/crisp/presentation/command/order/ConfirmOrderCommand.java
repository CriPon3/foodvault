package io.crisp.presentation.command.order;

import io.crisp.application.port.in.PlaceOrderUseCase;
import io.crisp.domain.order.Order;
import io.crisp.presentation.ConsoleFormatter;
import io.crisp.presentation.command.ConsoleCommandHandler;

import static java.lang.IO.println;

public class ConfirmOrderCommand implements ConsoleCommandHandler {
    private final PlaceOrderUseCase service;

    public ConfirmOrderCommand(PlaceOrderUseCase service) {
        this.service = service;
    }

    @Override
    public String command() {
        return "checkout";
    }

    @Override
    public void execute(String[] args) {
        try {
            println(new ConsoleFormatter()
                    .formatInfo("Order confirmed for %s Thank you!"
                            .formatted(service.confirmOrder().total().format())));
        } catch (IllegalStateException e) {
            println(new ConsoleFormatter()
                    .formatError(e.getMessage()));
        }
    }
}
