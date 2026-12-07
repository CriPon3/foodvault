package io.crisp.application.port.in;

import io.crisp.application.RecipeEventListener;
import io.crisp.domain.Recipe;
import io.crisp.domain.RecipeCategory;
import io.crisp.strategy.filter.RecipeFilterStrategy;
import io.crisp.strategy.sort.RecipeSortStrategy;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface ManageRecipesUseCase {
    void addRecipe(Recipe recipe);

    void removeRecipe(String recipeName);

    Optional<Recipe> findByName(String recipeName);

    Collection<Recipe> searchByName(String recipeName);

    Collection<Recipe> findByCategory(RecipeCategory recipeCategory);

    void registerListener(RecipeEventListener listener);

    /**
     * This variant of the method can be used without any filter.
     * @param sort Sorting strategy (e.g. by name) to be used.
     * @return Sorted list of recipes.
     */
    List<Recipe> listRecipes(RecipeSortStrategy sort);

    /**
     * @param sorter Sorting strategy (e.g. by name) to be used.
     * @param filter Filtering strategy (e.g. by category) to be used.
     * @return Sorted & filtered list of recipes.
     */
    List<Recipe> listRecipes(RecipeSortStrategy sorter, RecipeFilterStrategy filter);
}
