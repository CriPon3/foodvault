package io.crisp.application;

import io.crisp.domain.*;
import io.crisp.infrastructure.persistence.InMemoryMenuRepository;
import io.crisp.infrastructure.persistence.InMemoryRecipeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MenuServiceTest {

    private MenuService service;
    private Recipe cheeseburger;
    private final LocalDate today = LocalDate.of(2026, 4, 28);

    @BeforeEach
    void setUp() {
        RecipeService recipeService = new RecipeService(new InMemoryRecipeRepository());
        service = new MenuService(new InMemoryMenuRepository(), recipeService);

        cheeseburger = new Recipe("Cheeseburger", "Cheesy", Money.of("2.50"),
                List.of(new Ingredient("bun", 2, Unit.PIECES)),
                2, 10, 5, RecipeCategory.DINNER);

        recipeService.addRecipe(cheeseburger);
    }

    @Test
    void createMenu_thenFindByDate_returnsMenu() {
        service.createMenu("Dinner Menu", today);

        var result = service.findByDate(today);

        assertTrue(result.isPresent());
        assertEquals("Dinner Menu", result.get().name());
    }

    @Test
    void createMenu_blankName_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.createMenu("  ", today));
    }

    @Test
    void createMenu_nullDate_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.createMenu("Dinner Menu", null));
    }

    @Test
    void addRecipeToMenu_thenMenuContainsRecipe() {
        service.createMenu("Dinner Menu", today);
        service.addRecipeToMenu(today, "Cheeseburger");

        var menu = service.findByDate(today).get();

        assertEquals(1, menu.recipes().size());
        assertTrue(menu.recipes().contains(cheeseburger));
    }

    @Test
    void addRecipeToMenu_recipeNotFound_throwsException() {
        service.createMenu("Dinner Menu", today);

        assertThrows(IllegalArgumentException.class,
                () -> service.addRecipeToMenu(today, "Ghost Recipe"));
    }

    @Test
    void addRecipeToMenu_menuNotFound_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addRecipeToMenu(today, "Cheeseburger"));
    }
}