package io.crisp.application;

import io.crisp.domain.Recipe;

public interface RecipeEventListener {
    void onRecipeAdded(Recipe recipe);
}
