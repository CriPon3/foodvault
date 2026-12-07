package io.crisp.application;

import io.crisp.domain.Ingredient;
import io.crisp.domain.Recipe;

import java.util.ArrayList;
import java.util.List;

/**
 * Returns a new List&lt;Ingredient&gt; with quantities proportionally scaled to targetServings.
 * The original recipe is unchanged.
 */
public class NutritionCalculator {
    public List<Ingredient> scaleIngredients(Recipe recipe, int targetServings) {
        // Another way of input validation, albeit without error handling.
        //Objects.requireNonNull(recipe);
        if (recipe == null) {
            throw new IllegalArgumentException("Recipe must not be null!");
        }

        if (targetServings <= 0) {
            throw new IllegalArgumentException("Target servings must be positive!");
        }

        List<Ingredient> ingredients = recipe.getIngredients();
        List<Ingredient> result = new ArrayList<>();
        double scale = (double) targetServings / recipe.getNumberOfServings();

        for (Ingredient ing : ingredients) {
            result.add(new Ingredient(ing.name(), ing.quantity() * scale, ing.unit()));
        }

        return result;
    }
}
