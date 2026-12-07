package io.crisp.domain.builder;

import io.crisp.domain.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RecipeBuilderTest {

    @Test
    void build_withAllFields_returnsCorrectRecipe() {
        Recipe recipe = new RecipeBuilder()
                .withName("Cheeseburger")
                .withDescription("Cheesy and delicious")
                .withPrice(Money.of("2.5"))
                .withServings(2)
                .withPrepTime(10)
                .withCookTime(5)
                .withCategory(RecipeCategory.DINNER)
                .addIngredient(new Ingredient("bun", 2, Unit.PIECES))
                .build();

        assertEquals("Cheeseburger", recipe.getName());
        assertEquals(2, recipe.getNumberOfServings());
        assertEquals(15, recipe.totalTimeInMinutes());
    }

    @Test
    void build_withoutName_throwsException() {
        assertThrows(IllegalStateException.class, () ->
                new RecipeBuilder()
                        .withPrice(Money.of("1.0"))
                        .withServings(2)
                        .withCategory(RecipeCategory.DINNER)
                        .build()
        );
    }

    @Test
    void build_withoutCategory_throwsException() {
        assertThrows(IllegalStateException.class, () ->
                new RecipeBuilder()
                        .withName("Cheeseburger")
                        .withPrice(Money.of("2.5"))
                        .withServings(2)
                        .build()
        );
    }

    @Test
    void build_withNonPositiveServings_throwsException() {
        assertThrows(IllegalStateException.class, () ->
                new RecipeBuilder()
                        .withName("Cheeseburger")
                        .withPrice(Money.of("2.5"))
                        .withServings(0)
                        .withCategory(RecipeCategory.DINNER)
                        .build()
        );
    }

    @Test
    void build_withMultipleIngredients_allPresent() {
        Recipe recipe = new RecipeBuilder()
                .withName("Pancakes")
                .withPrice(Money.of("3.0"))
                .withServings(4)
                .withCategory(RecipeCategory.BREAKFAST)
                .addIngredient(new Ingredient("flour", 200, Unit.GRAM))
                .addIngredient(new Ingredient("milk", 150, Unit.MILLILITER))
                .build();

        assertEquals(2, recipe.getIngredients().size());
    }

    @Test
    void build_calledTwice_producesTwoIndependentRecipes() {
        RecipeBuilder builder = new RecipeBuilder()
                .withName("Tacos")
                .withPrice(Money.of("3.5"))
                .withServings(2)
                .withCategory(RecipeCategory.DINNER);

        Recipe first  = builder.build();
        Recipe second = builder.addIngredient(new Ingredient("tortilla", 3, Unit.PIECES)).build();

        assertEquals(0, first.getIngredients().size());
        assertEquals(1, second.getIngredients().size());
    }
}