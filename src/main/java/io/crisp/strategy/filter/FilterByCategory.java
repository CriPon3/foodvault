package io.crisp.strategy.filter;

import io.crisp.domain.Recipe;
import io.crisp.domain.RecipeCategory;

import java.util.List;

public class FilterByCategory implements RecipeFilterStrategy {
    private final RecipeCategory recipeCategory;

    public FilterByCategory(RecipeCategory recipeCategory) {
        this.recipeCategory = recipeCategory;
    }

    @Override
    public List<Recipe> filter(List<Recipe> recipes) {
        return recipes.stream()
                .filter(r -> r.getCategory().equals(recipeCategory))
                .toList();
    }
}
