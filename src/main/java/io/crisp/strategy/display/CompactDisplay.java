package io.crisp.strategy.display;

import io.crisp.domain.Recipe;

public class CompactDisplay implements RecipeDisplayStrategy {
    @Override
    public String display(Recipe recipe) {
        return "Recipe(\"%s\", \"%s\", ~%d min.)"
                .formatted(recipe.getName(), recipe.getCategory(), recipe.totalTimeInMinutes());
    }
}