package io.crisp.application.port.in;

import io.crisp.domain.Recipe;
import io.crisp.domain.RecipeCategory;

import java.util.List;

public interface BrowseMenuUseCase {
    List<Recipe> browseMenu();
    List<Recipe> browseMenu(RecipeCategory category);
}
