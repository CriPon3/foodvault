package io.crisp.strategy;

import io.crisp.domain.*;
import io.crisp.domain.builder.IngredientBuilder;
import io.crisp.domain.builder.RecipeBuilder;
import io.crisp.strategy.display.CompactDisplay;
import io.crisp.strategy.display.DetailedDisplay;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RecipeDisplayStrategyTest {

    private Recipe recipe;

    @BeforeEach
    void setUp() {
        recipe = new RecipeBuilder()
                .withName("Porridge")
                .withDescription("Warm and filling")
                .withPrice(Money.of("1.5"))
                .withCategory(RecipeCategory.BREAKFAST)
                .withServings(1)
                .withPrepTime(2)
                .withCookTime(5)
                .addIngredient(new IngredientBuilder()
                        .withName("oats").withQuantity(80).withUnit(Unit.GRAM).build())
                .addIngredient(new IngredientBuilder()
                        .withName("milk").withQuantity(200).withUnit(Unit.MILLILITER).build())
                .build();
    }

    @Test
    void compactDisplay_containsNameAndCategory() {
        String output = new CompactDisplay().display(recipe);

        assertTrue(output.contains("Porridge"));
        assertTrue(output.contains("BREAKFAST"));
    }

    @Test
    void compactDisplay_doesNotContainIngredients() {
        String output = new CompactDisplay().display(recipe);

        assertFalse(output.contains("oats"));
        assertFalse(output.contains("milk"));
    }

    @Test
    void detailedDisplay_containsNameAndDescription() {
        String output = new DetailedDisplay().display(recipe);

        assertTrue(output.contains("Porridge"));
        assertTrue(output.contains("Warm and filling"));
    }

    @Test
    void detailedDisplay_containsAllIngredients() {
        String output = new DetailedDisplay().display(recipe);

        assertTrue(output.contains("oats"));
        assertTrue(output.contains("milk"));
    }

    @Test
    void detailedDisplay_containsTotalTime() {
        String output = new DetailedDisplay().display(recipe);

        assertTrue(output.contains("7")); // 2 prep + 5 cook
    }
}