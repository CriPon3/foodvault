package io.crisp.strategy.display;

import io.crisp.domain.Recipe;

@FunctionalInterface
public interface RecipeDisplayStrategy {
    /**
     * @param recipe Recipe to be printed.
     * @return Textual, human-readable Recipe representation.
     */
    String display(Recipe recipe);
}
