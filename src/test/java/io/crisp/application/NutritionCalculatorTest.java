package io.crisp.application;

import io.crisp.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NutritionCalculatorTest {

    private NutritionCalculator calculator;
    private Recipe recipe;

    @BeforeEach
    void setUp() {
        calculator = new NutritionCalculator();

        recipe = new Recipe("Pancakes", "Fluffy", Money.of("3.00"),
                List.of(
                        new Ingredient("flour",  200, Unit.GRAM),
                        new Ingredient("milk",   150, Unit.MILLILITER),
                        new Ingredient("eggs",     2, Unit.PIECES)
                ),
                2, 5, 15, RecipeCategory.BREAKFAST);
    }

    @Test
    void scaleIngredients_doubleServings_doublesAllQuantities() {
        List<Ingredient> scaled = calculator.scaleIngredients(recipe, 4);

        assertEquals(400.0, scaled.get(0).quantity());
        assertEquals(300.0, scaled.get(1).quantity());
        assertEquals(4.0,   scaled.get(2).quantity());
    }

    @Test
    void scaleIngredients_sameServings_returnsSameQuantities() {
        List<Ingredient> scaled = calculator.scaleIngredients(recipe, 2);

        assertEquals(200.0, scaled.getFirst().quantity());
    }

    @Test
    void scaleIngredients_nullRecipe_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.scaleIngredients(null, 4));
    }

    @Test
    void scaleIngredients_nonPositiveServings_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.scaleIngredients(recipe, 0));
    }
}