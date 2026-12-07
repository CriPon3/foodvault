package io.crisp.presentation.command.order;

import io.crisp.application.port.in.PlaceOrderUseCase;
import io.crisp.presentation.ConsoleFormatter;
import io.crisp.presentation.command.ConsoleCommandHandler;

import java.util.Arrays;

import static java.lang.IO.println;

public class AddToOrderCommand implements ConsoleCommandHandler {
    private final PlaceOrderUseCase service;
    private static final int MINIMUM_NUMBER_OF_ARGUMENTS = 3;

    public AddToOrderCommand(PlaceOrderUseCase service) {
        this.service = service;
    }

    @Override
    public String command() {
        return "order";
    }

    @Override
    public void execute(String[] args) {
        try {
             ConsoleFormatter formatter = new ConsoleFormatter();

            if (args.length < MINIMUM_NUMBER_OF_ARGUMENTS) {
                println(formatter.formatError("Not enough arguments!"));
                return;
            }

            int size = args.length;

            String recipeName = String.join(" ", Arrays.copyOfRange(args, 1, size - 1));
            int quantity = Integer.parseInt(args[size - 1]);

            service.addToOrder(recipeName, quantity);

            println(formatter.formatInfo("Added %dx %s to your order.".formatted(quantity, recipeName)));
        } catch (NumberFormatException _) {
            println(new ConsoleFormatter().formatError("Invalid quantity was passed."));
        } catch (IllegalArgumentException e) {
            println(new ConsoleFormatter().formatError(e.getMessage()));
        }
    }
}
