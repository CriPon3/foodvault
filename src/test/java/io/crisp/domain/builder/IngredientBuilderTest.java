package io.crisp.domain.builder;

import io.crisp.domain.Ingredient;
import io.crisp.domain.Unit;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IngredientBuilderTest {

    @Test
    void build_withAllFields_returnsCorrectIngredient() {
        Ingredient ingredient = new IngredientBuilder()
                .withName("flour")
                .withQuantity(200)
                .withUnit(Unit.GRAM)
                .build();

        assertEquals("flour", ingredient.name());
        assertEquals(200, ingredient.quantity());
        assertEquals(Unit.GRAM, ingredient.unit());
    }

    @Test
    void build_withoutName_throwsException() {
        assertThrows(IllegalStateException.class, () ->
                new IngredientBuilder()
                        .withQuantity(200)
                        .withUnit(Unit.GRAM)
                        .build()
        );
    }

    @Test
    void build_withoutUnit_throwsException() {
        assertThrows(IllegalStateException.class, () ->
                new IngredientBuilder()
                        .withName("flour")
                        .withQuantity(200)
                        .build()
        );
    }

    @Test
    void build_withNonPositiveQuantity_throwsException() {
        assertThrows(IllegalStateException.class, () ->
                new IngredientBuilder()
                        .withName("flour")
                        .withQuantity(0)
                        .withUnit(Unit.GRAM)
                        .build()
        );
    }
}