package io.crisp.presentation;

import io.crisp.domain.*;
import io.crisp.domain.builder.IngredientBuilder;
import io.crisp.domain.builder.RecipeBuilder;
import io.crisp.strategy.display.CompactDisplay;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleFormatterTest {

    private final ConsoleFormatter formatter = new ConsoleFormatter();

    private final Recipe porridge = new RecipeBuilder()
            .withName("Porridge")
            .withDescription("Warm and filling")
            .withPrice(Money.of("1.50"))
            .withCategory(RecipeCategory.BREAKFAST)
            .withServings(1)
            .withPrepTime(2).withCookTime(5)
            .addIngredient(new IngredientBuilder()
                    .withName("oats").withQuantity(80).withUnit(Unit.GRAM).build())
            .build();

    @Test
    void formatRecipeList_containsAllNames() {
        List<Recipe> recipes = List.of(porridge);
        String output = formatter.formatRecipeList(recipes, new CompactDisplay());

        assertTrue(output.contains("Porridge"));
    }

    @Test
    void formatRecipeList_emptyList_returnsHelpfulMessage() {
        String output = formatter.formatRecipeList(List.of(), new CompactDisplay());

        assertFalse(output.isBlank());
        assertFalse(output.contains("null"));
    }

    @Test
    void formatRecipe_containsNameAndIngredients() {
        String output = formatter.formatRecipe(porridge);

        assertTrue(output.contains("Porridge"));
        assertTrue(output.contains("oats"));
    }

    @Test
    void formatError_containsMessage() {
        String output = formatter.formatError("Something went wrong");

        assertTrue(output.contains("Something went wrong"));
    }
}