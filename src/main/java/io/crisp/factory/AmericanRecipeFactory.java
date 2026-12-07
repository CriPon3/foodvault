package io.crisp.factory;

import io.crisp.domain.*;
import io.crisp.domain.builder.IngredientBuilder;
import io.crisp.domain.builder.RecipeBuilder;

import java.util.Random;

public class AmericanRecipeFactory implements RecipeFactory {

    @Override
    public Recipe createSampleRecipe() {
        return (new Random().nextBoolean() ? createCheeseburger() : createFrenchFries());
    }

    public Recipe createCheeseburger() {
        Ingredient burgerBuns = new IngredientBuilder()
                .withName("Burger Buns").withQuantity(2).withUnit(Unit.PIECES)
                .build();

        Ingredient groundBeef = new IngredientBuilder()
                .withName("Ground Beef").withQuantity(250).withUnit(Unit.GRAM)
                .build();

        Ingredient cheese = new IngredientBuilder()
                .withName("Cheese").withQuantity(2).withUnit(Unit.SLICES)
                .build();

        Ingredient tomato = new IngredientBuilder()
                .withName("Tomato").withQuantity(3).withUnit(Unit.SLICES)
                .build();

        Ingredient ketchup = new IngredientBuilder()
                .withName("Ketchup").withQuantity(50).withUnit(Unit.MILLILITER)
                .build();

        return new RecipeBuilder()
                .withName("Cheeseburger")
                .withDescription("cheesy & yummy!")
                .withPrice(Money.of("2.5"))
                .withServings(2)
                .withPrepTime(15)
                .withCookTime(5)
                .withCategory(RecipeCategory.DINNER)
                .addIngredient(burgerBuns)
                .addIngredient(groundBeef)
                .addIngredient(cheese)
                .addIngredient(tomato)
                .addIngredient(ketchup)
                .build();
    }

    public Recipe createFrenchFries() {
        Ingredient potato = new IngredientBuilder()
                .withName("Potato").withQuantity(15).withUnit(Unit.SLICES)
                .build();

        Ingredient salt = new IngredientBuilder()
                .withName("Salt").withQuantity(5).withUnit(Unit.GRAM)
                .build();

        Ingredient mayonnaise = new IngredientBuilder()
                .withName("Mayonnaise").withQuantity(10).withUnit(Unit.MILLILITER)
                .build();

        return new RecipeBuilder()
                .withName("French Fries")
                .withDescription("Crunchy!")
                .withPrice(Money.of("1.0"))
                .withServings(3)
                .withPrepTime(5)
                .withCookTime(10)
                .withCategory(RecipeCategory.SNACK)
                .addIngredient(potato)
                .addIngredient(salt)
                .addIngredient(mayonnaise)
                .build();
    }
}