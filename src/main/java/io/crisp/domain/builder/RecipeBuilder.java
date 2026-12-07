package io.crisp.domain.builder;

import io.crisp.domain.Ingredient;
import io.crisp.domain.Money;
import io.crisp.domain.Recipe;
import io.crisp.domain.RecipeCategory;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RecipeBuilder {
    private String name;
    private String description;
    private Money price;
    private final List<Ingredient> ingredients = new ArrayList<>();
    private int numberOfServings;
    private int preparationTimeInMinutes;
    private int cookingTimeInMinutes;
    private RecipeCategory category;

    public RecipeBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public RecipeBuilder withDescription(String description) {
        this.description = description;
        return this;
    }

    public RecipeBuilder withPrice(Money price) {
        this.price = price;
        return this;
    }

    public RecipeBuilder withServings(int numberOfServings) {
        this.numberOfServings = numberOfServings;
        return this;
    }

    public RecipeBuilder withPrepTime(int preparationTimeInMinutes) {
        this.preparationTimeInMinutes = preparationTimeInMinutes;
        return this;
    }

    public RecipeBuilder withCookTime(int cookingTimeInMinutes) {
        this.cookingTimeInMinutes = cookingTimeInMinutes;
        return this;
    }

    public RecipeBuilder withCategory(RecipeCategory category) {
        this.category = category;
        return this;
    }

    public RecipeBuilder addIngredient(Ingredient ingredient) {
        this.ingredients.add(ingredient);
        return this;
    }

    private void validate() {
        if (name == null || this.name.isBlank()) {
            throw new IllegalStateException("Recipe name is required.");
        }

        if (price == null) {
            throw new IllegalStateException("Recipe price is required.");
        }

        if (!price.isPositive()) {
            throw new IllegalStateException("Recipe price must be positive.");
        }

        if (this.category == null) {
            throw new IllegalStateException("Recipe category is required.");
        }

        if (this.numberOfServings <= 0) {
            throw new IllegalStateException("Number of servings must be positive.");
        }
    }

    public Recipe build() {
        validate();
        return new Recipe(name, description, price, ingredients,
                numberOfServings, preparationTimeInMinutes,
                cookingTimeInMinutes, category);
    }
}
