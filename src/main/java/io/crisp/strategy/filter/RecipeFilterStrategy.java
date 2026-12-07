package io.crisp.strategy.filter;

import io.crisp.domain.Recipe;

import java.util.List;

@FunctionalInterface
public interface RecipeFilterStrategy {
    List<Recipe> filter(List<Recipe> recipes);
}