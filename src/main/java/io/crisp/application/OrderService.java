package io.crisp.application;

import io.crisp.application.port.in.ManageRecipesUseCase;
import io.crisp.application.port.in.PlaceOrderUseCase;
import io.crisp.application.port.out.OrderRepository;
import io.crisp.domain.Recipe;
import io.crisp.domain.order.Order;

import java.util.List;
import java.util.Optional;

public class OrderService implements PlaceOrderUseCase {

    private Order currentOrder;
    private final ManageRecipesUseCase recipeService;
    private final OrderRepository orderRepository;

    public OrderService(ManageRecipesUseCase recipeService, OrderRepository orderRepository) {
        this.recipeService = recipeService;
        this.orderRepository = orderRepository;
        this.currentOrder = resetOrder();
    }

    @Override
    public void addToOrder(String recipeName, int quantity) {
        Optional<Recipe> recipe = recipeService.findByName(recipeName);

        if (recipe.isEmpty()) {
            throw new IllegalArgumentException("Recipe \"%s\" could not be found!".formatted(recipeName));
        }

        currentOrder.addItem(recipe.get(), quantity);
    }

    @Override
    public Order confirmOrder() {
        currentOrder.confirm();
        orderRepository.save(currentOrder);
        Order confirmedOrder = currentOrder;
        currentOrder = resetOrder();

        return confirmedOrder;
    }

    @Override
    public Order cancelOrder() {
        currentOrder.cancel();
        orderRepository.save(currentOrder);
        Order cancelledOrder = currentOrder;
        currentOrder = resetOrder();

        return cancelledOrder;
    }

    @Override
    public Order viewOrder() {
        return currentOrder;
    }

    private Order resetOrder() {
        return new Order(List.of());
    }
}