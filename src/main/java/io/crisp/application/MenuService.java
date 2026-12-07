package io.crisp.application;

import io.crisp.application.port.in.ManageMenusUseCase;
import io.crisp.application.port.in.ManageRecipesUseCase;
import io.crisp.domain.Menu;
import io.crisp.domain.Recipe;
import io.crisp.application.port.out.MenuRepository;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Optional;

public class MenuService implements ManageMenusUseCase {

    private final MenuRepository menuRepository;
    private final ManageRecipesUseCase recipeService;

    public MenuService(MenuRepository menuRepository, ManageRecipesUseCase recipeService) {
        this.menuRepository = menuRepository;
        this.recipeService = recipeService;
    }

    @Override
    public void createMenu(String name, LocalDate date) {

        if (date == null) {
            throw new IllegalArgumentException("Date must not be empty!");
        }

        Optional<Menu> menu = menuRepository.findByDate(date);

        if (menu.isPresent()) {
            throw new IllegalArgumentException("A menu for %s already exists!".formatted(date));
        }

        menuRepository.save(new Menu(name, date, Collections.emptyList()));
    }

    @Override
    public void addRecipeToMenu(LocalDate date, String recipeName) {

        Optional<Menu> menu = menuRepository.findByDate(date);
        Optional<Recipe> recipe = recipeService.findByName(recipeName);

        if (menu.isEmpty()) {
            throw new IllegalArgumentException("Menu from \"%s\" does not exist!"
                    .formatted(date));
        }

        if (recipe.isEmpty()) {
            throw new IllegalArgumentException("Recipe \"%s\" does not exist!"
                    .formatted(recipeName));
        }

        menu.get().addRecipe(recipe.get());
    }

    /**
     * Delegates menu retrieval to the repository.
     */
    @Override
    public Optional<Menu> findByDate(LocalDate date) {
        return menuRepository.findByDate(date);
    }
}