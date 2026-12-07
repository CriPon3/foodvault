package io.crisp.strategy.sort;

import io.crisp.domain.Recipe;

import java.util.List;

@FunctionalInterface
public interface RecipeSortStrategy {
    List<Recipe> sort(List<Recipe> recipes);
}