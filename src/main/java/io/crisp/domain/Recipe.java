package io.crisp.domain;

import java.util.List;
import java.util.Objects;

public class Recipe {
    private final String name;
    private final String description;
    private final Money price;
    private final List<Ingredient> ingredients;
    private final int numberOfServings;
    private final int preparationTimeInMinutes;
    private final int cookingTimeInMinutes;
    private final RecipeCategory category;

    public Recipe(String name, String description, Money price, List<Ingredient> ingredients,
                  int numberOfServings, int preparationTimeInMinutes, int cookingTimeInMinutes,
                  RecipeCategory category) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank!");
        }

        Objects.requireNonNull(price, "Price cannot be null!");

        if (!price.isPositive()) {
            throw new IllegalArgumentException("Price must be positive!");
        }

        if (numberOfServings <= 0) {
            throw new IllegalArgumentException("Number of servings must be positive!");
        }

        if (preparationTimeInMinutes < 0 || cookingTimeInMinutes < 0) {
            throw new IllegalArgumentException("Time value must be non-negative!");
        }

        this.name = name;
        this.description = description;
        this.price = price;
        this.ingredients = List.copyOf(Objects.requireNonNull(ingredients,  "Ingredients cannot be null!"));
        this.numberOfServings = numberOfServings;
        this.preparationTimeInMinutes = preparationTimeInMinutes;
        this.cookingTimeInMinutes = cookingTimeInMinutes;
        this.category = Objects.requireNonNull(category);
    }

    public String getName() {
        return name;
    }

    public Money getPrice() { return price; }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    public int getNumberOfServings() {
        return numberOfServings;
    }

    public RecipeCategory getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public int totalTimeInMinutes() {
        return preparationTimeInMinutes + cookingTimeInMinutes;
    }
}