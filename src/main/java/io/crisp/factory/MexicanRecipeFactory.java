package io.crisp.factory;

import io.crisp.domain.*;
import io.crisp.domain.builder.IngredientBuilder;
import io.crisp.domain.builder.RecipeBuilder;

public class MexicanRecipeFactory implements RecipeFactory {
    @Override
    public Recipe createSampleRecipe() {
        Ingredient avocado = new IngredientBuilder()
                .withName("Avocado")
                .withQuantity(1.5)
                .withUnit(Unit.CUP)
                .build();

        Ingredient salt = new IngredientBuilder()
                .withName("Salt")
                .withQuantity(0.25)
                .withUnit(Unit.TEASPOON)
                .build();

        Ingredient limeJuice = new IngredientBuilder()
                .withName("Lime Juice")
                .withQuantity(1)
                .withUnit(Unit.TABLESPOON)
                .build();

        Ingredient onion = new IngredientBuilder()
                .withName("Onion")
                .withQuantity(0.25)
                .withUnit(Unit.CUP)
                .build();

        return new RecipeBuilder()
                .withName("Guacamole")
                .withDescription("Mexican Salsa!")
                .withPrice(Money.of("1.5"))
                .withServings(1)
                .withPrepTime(10)
                .withCategory(RecipeCategory.DIP)
                .addIngredient(avocado)
                .addIngredient(salt)
                .addIngredient(limeJuice)
                .addIngredient(onion)
                .build();
    }
}
