package io.crisp;

import io.crisp.application.OrderService;
import io.crisp.application.RecipeService;
import io.crisp.application.port.in.PlaceOrderUseCase;
import io.crisp.application.port.out.OrderRepository;
import io.crisp.application.port.out.RecipeRepository;
import io.crisp.factory.AmericanRecipeFactory;
import io.crisp.factory.ItalianRecipeFactory;
import io.crisp.infrastructure.logging.RecipeAuditLog;
import io.crisp.infrastructure.persistence.InMemoryOrderRepository;
import io.crisp.infrastructure.persistence.InMemoryRecipeRepository;
import io.crisp.presentation.ConsoleRouter;
import io.crisp.presentation.command.*;
import io.crisp.presentation.command.order.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        RecipeRepository recipeRepository = new InMemoryRecipeRepository();
        OrderRepository orderRepository = new InMemoryOrderRepository();

        RecipeService recipeService = new RecipeService(recipeRepository);
        PlaceOrderUseCase orderService = new OrderService(recipeService, orderRepository);
        recipeService.registerListener(new RecipeAuditLog());
        recipeService.addRecipe(new ItalianRecipeFactory().createSampleRecipe());
        recipeService.addRecipe(new AmericanRecipeFactory().createCheeseburger());

        List<ConsoleCommandHandler> handlers = new ArrayList<>();
        handlers.add(new BrowseMenuCommand(recipeService));
        handlers.add(new AddToOrderCommand(orderService));
        handlers.add(new ViewOrderCommand(orderService));
        handlers.add(new ConfirmOrderCommand(orderService));
        handlers.add(new CancelOrderCommand(orderService));
        handlers.add(new HelpCommand(handlers));

        IO.println("Launching Digital Kiosk...");
        new ConsoleRouter(handlers).start();
    }
}