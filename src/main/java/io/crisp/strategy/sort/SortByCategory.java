package io.crisp.strategy.sort;

import io.crisp.domain.Recipe;

import java.util.Comparator;
import java.util.List;

public class SortByCategory implements RecipeSortStrategy {
    @Override
    public List<Recipe> sort(List<Recipe> recipes) {
        Comparator<Recipe> comparator = Comparator.comparing(Recipe::getCategory);
        return recipes.stream()
                .sorted(comparator)
                .toList();
    }
}
