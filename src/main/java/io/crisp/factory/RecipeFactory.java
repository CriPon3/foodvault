package io.crisp.factory;

import io.crisp.domain.Recipe;

@FunctionalInterface
public interface RecipeFactory {
    Recipe createSampleRecipe();
}
