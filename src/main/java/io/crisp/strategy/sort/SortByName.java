package io.crisp.strategy.sort;

import io.crisp.domain.Recipe;

import java.util.Comparator;
import java.util.List;

public class SortByName implements RecipeSortStrategy {
    @Override
    public List<Recipe> sort(List<Recipe> recipes) {
        return recipes.stream()
                .sorted(Comparator.comparing(Recipe::getName))
                .toList();
    }
}