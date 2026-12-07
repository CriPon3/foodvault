package io.crisp.application;

import io.crisp.domain.*;
import io.crisp.infrastructure.persistence.InMemoryRecipeRepository;
import io.crisp.application.port.out.RecipeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RecipeServiceTest {

    private RecipeService service;
    private Recipe cheeseburger;
    private Recipe pancakes;
    private Recipe tacos;

    @BeforeEach
    void setUp() {
        RecipeRepository repository = new InMemoryRecipeRepository();
        service = new RecipeService(repository);

        cheeseburger = new Recipe("Cheeseburger", "Cheesy", Money.of("2.50"),
                List.of(new Ingredient("bun", 2, Unit.PIECES)),
                2, 10, 5, RecipeCategory.DINNER);

        pancakes = new Recipe("Pancakes", "Fluffy", Money.of("3.00"),
                List.of(new Ingredient("flour", 200, Unit.GRAM)),
                4, 5, 15, RecipeCategory.BREAKFAST);

        tacos = new Recipe("Tacos", "Spicy", Money.of("3.50"),
                List.of(new Ingredient("tortilla", 3, Unit.PIECES)),
                2, 10, 5, RecipeCategory.DINNER);
    }

    @Test
    void addRecipe_thenFindByName_returnsRecipe() {
        service.addRecipe(cheeseburger);

        var result = service.findByName("Cheeseburger");

        assertTrue(result.isPresent());
        assertEquals(cheeseburger, result.get());
    }

    @Test
    void addRecipe_nullRecipe_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> service.addRecipe(null));
    }

    @Test
    void findByCategory_returnsOnlyMatchingRecipes() {
        service.addRecipe(cheeseburger);
        service.addRecipe(pancakes);
        service.addRecipe(tacos);

        Collection<Recipe> dinners = service.findByCategory(RecipeCategory.DINNER);

        assertEquals(2, dinners.size());
        assertTrue(dinners.contains(cheeseburger));
        assertTrue(dinners.contains(tacos));
        assertFalse(dinners.contains(pancakes));
    }

    @Test
    void searchByName_partialMatch_returnsMatchingRecipes() {
        service.addRecipe(cheeseburger);
        service.addRecipe(pancakes);

        Collection<Recipe> results = service.searchByName("cheese");

        assertEquals(1, results.size());
        assertTrue(results.contains(cheeseburger));
    }

    @Test
    void searchByName_isCaseInsensitive() {
        service.addRecipe(cheeseburger);

        assertFalse(service.searchByName("CHEESE").isEmpty());
        assertFalse(service.searchByName("Cheese").isEmpty());
    }

    @Test
    void removeRecipe_thenFind_returnsEmpty() {
        service.addRecipe(cheeseburger);
        service.removeRecipe("Cheeseburger");

        assertTrue(service.findByName("Cheeseburger").isEmpty());
    }
}