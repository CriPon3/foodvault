package io.crisp.application;

import io.crisp.application.port.in.PlaceOrderUseCase;
import io.crisp.application.port.out.OrderRepository;
import io.crisp.application.port.out.RecipeRepository;
import io.crisp.domain.Money;
import io.crisp.domain.Recipe;
import io.crisp.domain.RecipeCategory;
import io.crisp.domain.builder.RecipeBuilder;
import io.crisp.domain.order.Order;
import io.crisp.domain.order.OrderStatus;
import io.crisp.infrastructure.persistence.InMemoryOrderRepository;
import io.crisp.infrastructure.persistence.InMemoryRecipeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private PlaceOrderUseCase service;
    private OrderRepository orderRepository;

    @BeforeEach
    void setUp() {
        RecipeRepository recipeRepository = new InMemoryRecipeRepository();
        orderRepository = new InMemoryOrderRepository();
        RecipeService recipeService = new RecipeService(recipeRepository);

        Recipe cheeseburger = new RecipeBuilder()
                .withName("Cheeseburger")
                .withPrice(Money.of("1.50"))
                .withCategory(RecipeCategory.SNACK)
                .withPrepTime(15)
                .withServings(1)
                .build();

        recipeService.addRecipe(cheeseburger);

        service = new OrderService(recipeService, orderRepository);
    }

    @Test
    void addToOrder_unknownRecipe_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> service.addToOrder("Hamburger", 2));
    }

    @Test
    void confirmOrder_emptyOrder_throwsException() {
        assertThrows(IllegalStateException.class, () -> service.confirmOrder());
    }

    @Test
    void confirmOrder_validOrder_returnsOrderAndResetsCurrentOne() {
        Order before = service.viewOrder();
        service.addToOrder("Cheeseburger", 2);
        Order confirmed = service.confirmOrder();

        assertSame(before, confirmed);
        assertEquals(OrderStatus.CONFIRMED, before.getStatus());
        assertNotSame(confirmed, service.viewOrder());
        assertTrue(service.viewOrder().getItems().isEmpty());
    }

    @Test
    void cancelOrder_currentOrder_statusIsCancelled() {
        assertEquals(OrderStatus.CANCELLED, service.cancelOrder().getStatus());
    }

    @Test
    void confirmOrder_twiceInARow_secondCallFails() {
        service.addToOrder("Cheeseburger", 2);
        service.confirmOrder();

        assertThrows(IllegalStateException.class, () -> service.confirmOrder());
    }

    @Test
    void confirmOrder_currentOrder_getsSaved() {
        service.addToOrder("Cheeseburger", 2);
        Order order = service.confirmOrder();

        assertTrue(orderRepository.findById(order.getId()).isPresent());
    }
}