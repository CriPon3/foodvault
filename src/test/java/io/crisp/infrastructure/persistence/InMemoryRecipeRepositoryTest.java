package io.crisp.infrastructure.persistence;

import io.crisp.domain.*;
import io.crisp.application.port.out.RecipeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryRecipeRepositoryTest {

    private RecipeRepository repository;
    private Recipe cheeseburger;
    private Recipe pancakes;

    @BeforeEach
    void setUp() {
        repository = new InMemoryRecipeRepository();

        cheeseburger = new Recipe(
                "Cheeseburger", "Cheesy and delicious", Money.of("2.5"),
                List.of(new Ingredient("bun", 2, Unit.PIECES)),
                2, 10, 5, RecipeCategory.DINNER
        );

        pancakes = new Recipe(
                "Pancakes", "Fluffy breakfast", Money.of("3.0"),
                List.of(new Ingredient("flour", 200, Unit.GRAM)),
                4, 5, 15, RecipeCategory.BREAKFAST
        );
    }

    @Test
    void save_thenFindByName_returnsRecipe() {
        repository.save(cheeseburger);

        var result = repository.findByName("Cheeseburger");

        assertTrue(result.isPresent());
        assertEquals(cheeseburger, result.get());
    }

    @Test
    void findByName_isCaseInsensitive() {
        repository.save(cheeseburger);

        assertTrue(repository.findByName("CHEESEBURGER").isPresent());
        assertTrue(repository.findByName("cheeseburger").isPresent());
        assertTrue(repository.findByName("ChEeSeBuRgEr").isPresent());
    }

    @Test
    void findByName_whenNotFound_returnsEmptyOptional() {
        var result = repository.findByName("Tacos");

        assertTrue(result.isEmpty());
    }

    @Test
    void findByCategory_returnsOnlyMatchingRecipes() {
        repository.save(cheeseburger);
        repository.save(pancakes);

        Collection<Recipe> dinners = repository.findByCategory(RecipeCategory.DINNER);

        assertEquals(1, dinners.size());
        assertTrue(dinners.contains(cheeseburger));
        assertFalse(dinners.contains(pancakes));
    }

    @Test
    void deleteByName_removesRecipe() {
        repository.save(cheeseburger);
        repository.deleteByName("Cheeseburger");

        assertTrue(repository.findByName("Cheeseburger").isEmpty());
    }

    @Test
    void deleteByName_isCaseInsensitive() {
        repository.save(cheeseburger);
        repository.deleteByName("CHEESEBURGER");

        assertTrue(repository.findByName("Cheeseburger").isEmpty());
    }

    @Test
    void retrieveAll_returnsAllSavedRecipes() {
        repository.save(cheeseburger);
        repository.save(pancakes);

        Collection<Recipe> all = repository.retrieveAll();

        assertEquals(2, all.size());
        assertTrue(all.contains(cheeseburger));
        assertTrue(all.contains(pancakes));
    }

    @Test
    void save_existingName_overwritesPreviousEntry() {
        repository.save(cheeseburger);

        Recipe updatedBurger = new Recipe(
                "Cheeseburger", "New and improved", Money.of("3.0"),
                List.of(new Ingredient("bun", 2, Unit.PIECES)),
                4, 10, 5, RecipeCategory.DINNER
        );
        repository.save(updatedBurger);

        assertEquals(1, repository.retrieveAll().size());
        assertEquals("New and improved", repository.findByName("Cheeseburger").get().getDescription());
    }
}
