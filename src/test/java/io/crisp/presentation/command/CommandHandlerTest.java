package io.crisp.presentation.command;

import io.crisp.application.MenuService;
import io.crisp.application.RecipeService;
import io.crisp.application.port.out.MenuRepository;
import io.crisp.application.port.out.RecipeRepository;
import io.crisp.infrastructure.persistence.InMemoryMenuRepository;
import io.crisp.infrastructure.persistence.InMemoryRecipeRepository;
import org.junit.jupiter.api.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class CommandHandlerTest {

    private RecipeService recipeService;
    private MenuService menuService;

    // Captures everything printed to System.out during each test
    private final ByteArrayOutputStream output = new ByteArrayOutputStream();
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        RecipeRepository recipeRepo = new InMemoryRecipeRepository();
        MenuRepository menuRepo    = new InMemoryMenuRepository();
        recipeService = new RecipeService(recipeRepo);
        menuService   = new MenuService(menuRepo, recipeService);

        originalOut = System.out;
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    // ── AddRecipeCommand ────────────────────────────────────────────

    @Test
    void addRecipe_validArgs_savesRecipe() {
        // args: ["add-recipe", "Tacos", "DINNER", "2", "10", "5"]
        // name=Tacos  category=DINNER  servings=2  prepTime=10  cookTime=5
        new AddRecipeCommand(recipeService)
                .execute(new String[]{"add-recipe", "Tacos", "3.00", "DINNER", "2", "10", "5"});

        assertTrue(recipeService.findByName("Tacos").isPresent());
    }

    @Test
    void addRecipe_missingArgs_printsError() {
        new AddRecipeCommand(recipeService)
                .execute(new String[]{"add-recipe"});

        assertTrue(output.toString().contains("[ERROR]"));
    }

    // ── ListRecipesCommand ──────────────────────────────────────────

    @Test
    void listRecipes_noRecipes_printsHelpfulMessage() {
        new ListRecipesCommand(recipeService)
                .execute(new String[]{"list-recipes"});

        String out = output.toString();
        assertFalse(out.isBlank());
        assertFalse(out.contains("null"));
    }

    @Test
    void listRecipes_withRecipes_printsNames() {
        new AddRecipeCommand(recipeService)
                .execute(new String[]{"add-recipe", "Tacos", "3.0", "DINNER", "2", "10", "5"});

        output.reset(); // clear "Recipe added" confirmation before listing

        new ListRecipesCommand(recipeService)
                .execute(new String[]{"list-recipes"});

        assertTrue(output.toString().contains("Tacos"));
    }

    // ── ShowMenuCommand ─────────────────────────────────────────────

    @Test
    void showMenu_noMenuForDate_printsError() {
        new ShowMenuCommand(menuService)
                .execute(new String[]{"show-menu", "2026-04-28"});

        assertTrue(output.toString().contains("[ERROR]"));
    }
}