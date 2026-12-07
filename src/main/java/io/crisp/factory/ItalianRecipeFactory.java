package io.crisp.factory;

import io.crisp.domain.*;
import io.crisp.domain.builder.IngredientBuilder;
import io.crisp.domain.builder.RecipeBuilder;

public class ItalianRecipeFactory implements RecipeFactory {
    @Override
    public Recipe createSampleRecipe() {
        Ingredient fettuccinePasta = new IngredientBuilder()
                .withName("Fettuccine Pasta")
                .withQuantity(500)
                .withUnit(Unit.GRAM)
                .build();

        Ingredient parmigianoReggiano = new  IngredientBuilder()
                .withName("Parmigiano Reggiano")
                .withQuantity(100)
                .withUnit(Unit.GRAM)
                .build();

        Ingredient butter = new IngredientBuilder()
                .withName("Butter")
                .withQuantity(2)
                .withUnit(Unit.TABLESPOON)
                .build();

        return new RecipeBuilder()
                .withName("Fettuccine Alfredo")
                .withDescription("Creamy Pasta!")
                .withPrice(Money.of("7.5"))
                .withServings(4)
                .withPrepTime(5)
                .withCookTime(10)
                .withCategory(RecipeCategory.DINNER)
                .addIngredient(fettuccinePasta)
                .addIngredient(parmigianoReggiano)
                .addIngredient(butter)
                .build();
    }
}
