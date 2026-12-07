package io.crisp.application.port.out;

import io.crisp.domain.Recipe;
import io.crisp.domain.RecipeCategory;

import java.util.Collection;
import java.util.Optional;

public interface RecipeRepository {
    void save(Recipe recipe);
    Optional<Recipe> findByName(String recipeName);
    Collection<Recipe> findByCategory(RecipeCategory recipeCategory);
    void deleteByName(String recipeName);
    Collection<Recipe> retrieveAll();
}