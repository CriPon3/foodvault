package io.crisp.infrastructure.persistence;

import io.crisp.application.port.out.RecipeRepository;
import io.crisp.domain.Recipe;
import io.crisp.domain.RecipeCategory;

import java.util.*;

public class InMemoryRecipeRepository implements RecipeRepository {

    private final Map<String, Recipe> recipes;

    public InMemoryRecipeRepository() {
        this.recipes = new HashMap<>();
    }

    @Override
    public void save(Recipe recipe) {
        recipes.put(recipe.getName().toLowerCase(), recipe);
    }

    /**
     * @see <a href=
     * "https://docs.oracle.com/en/java/javase/21/docs/api///java.base/java/util/stream/package-summary.html#StreamOps">
     * Java Streams Documentation</a>
     */
    @Override
    public Optional<Recipe> findByName(String recipeName) {
        return recipes.values()
                .stream()
                .filter((Recipe rcp) -> recipeName.equalsIgnoreCase(rcp.getName()))
                .findFirst();
    }

    @Override
    public List<Recipe> findByCategory(RecipeCategory recipeCategory) {
        return recipes.values()
                .stream()
                .filter(rcp -> recipeCategory.equals(rcp.getCategory()))
                .toList();
    }

    @Override
    public void deleteByName(String recipeName) {
        recipes.remove(recipeName.toLowerCase());
    }

    @Override
    public List<Recipe> retrieveAll() {
        return recipes.values()
                .stream()
                .toList();
    }
}