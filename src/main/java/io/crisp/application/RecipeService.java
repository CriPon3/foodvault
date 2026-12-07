package io.crisp.application;

import io.crisp.application.port.in.BrowseMenuUseCase;
import io.crisp.application.port.in.ManageRecipesUseCase;
import io.crisp.domain.Recipe;
import io.crisp.domain.RecipeCategory;
import io.crisp.application.port.out.RecipeRepository;
import io.crisp.strategy.filter.FilterByCategory;
import io.crisp.strategy.filter.RecipeFilterStrategy;
import io.crisp.strategy.sort.RecipeSortStrategy;
import io.crisp.strategy.sort.SortByCategory;
import io.crisp.strategy.sort.SortByName;

import java.util.*;
import java.util.function.Predicate;

public class RecipeService implements ManageRecipesUseCase, BrowseMenuUseCase {

    private final RecipeRepository repository;
    private final List<RecipeEventListener> listeners = new ArrayList<>();

    public RecipeService(RecipeRepository repository) {
        this.repository = repository;
    }

    @Override
    public void addRecipe(Recipe recipe) {
        if (recipe == null) {
            throw new IllegalArgumentException("Recipe cannot be null!");
        }
        repository.save(recipe);

        listeners.forEach(listener -> listener.onRecipeAdded(recipe));
    }

    @Override
    public void removeRecipe(String recipeName) {
        repository.deleteByName(recipeName);
    }

    @Override
    public Optional<Recipe> findByName(String recipeName) {
        return repository.findByName(recipeName);
    }

    @Override
    public Collection<Recipe> searchByName(String recipeName) {
        String query = recipeName.trim().toLowerCase();
        Collection<Recipe> recipes = repository.retrieveAll();
        Predicate<Recipe> recipeMatches =
                (Recipe recipe) -> recipe.getName().toLowerCase().contains(query);

        return recipes
                .stream()
                .filter(recipeMatches)
                .toList();
    }

    @Override
    public Collection<Recipe> findByCategory(RecipeCategory recipeCategory) {
        return repository.findByCategory(recipeCategory);
    }

    @Override
    public void registerListener(RecipeEventListener listener) {
        listeners.add(listener);
    }

    @Override
    public List<Recipe> listRecipes(RecipeSortStrategy sorter) {
        return sorter.sort(repository.retrieveAll().stream().toList());
    }

    @Override
    public List<Recipe> listRecipes(RecipeSortStrategy sorter, RecipeFilterStrategy filter) {
        List<Recipe> allRecipes = repository
                .retrieveAll()
                .stream()
                .toList();

        // filter first (smaller set), then sort (less work)
        return sorter.sort(filter.filter(allRecipes));
    }

    @Override
    public List<Recipe> browseMenu() {
        return listRecipes(new SortByCategory());
    }

    @Override
    public List<Recipe> browseMenu(RecipeCategory category) {
        return listRecipes(new SortByName(), new FilterByCategory(category));
    }
}