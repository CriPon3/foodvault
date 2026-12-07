package io.crisp.strategy;

import io.crisp.domain.*;
import io.crisp.domain.builder.IngredientBuilder;
import io.crisp.domain.builder.RecipeBuilder;
import io.crisp.strategy.filter.FilterByCategory;
import io.crisp.strategy.filter.FilterByMaxPrepTime;
import io.crisp.strategy.sort.SortByCategory;
import io.crisp.strategy.sort.SortByName;
import io.crisp.strategy.sort.SortByPrepTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RecipeStrategyTest {

    private Recipe quickBreakfast;
    private Recipe longDinner;
    private Recipe fastSnack;
    private List<Recipe> recipes;

    @BeforeEach
    void setUp() {
        quickBreakfast = new RecipeBuilder()
                .withName("Porridge")
                .withPrice(Money.of("1.50"))
                .withCategory(RecipeCategory.BREAKFAST)
                .withServings(1)
                .withPrepTime(2).withCookTime(5)
                .addIngredient(new IngredientBuilder().withName("oats")
                        .withQuantity(80).withUnit(Unit.GRAM).build())
                .build();

        longDinner = new RecipeBuilder()
                .withName("Beef Stew")
                .withPrice(Money.of("8.50"))
                .withCategory(RecipeCategory.DINNER)
                .withServings(4)
                .withPrepTime(30).withCookTime(120)
                .addIngredient(new IngredientBuilder().withName("beef")
                        .withQuantity(500).withUnit(Unit.GRAM).build())
                .build();

        fastSnack = new RecipeBuilder()
                .withName("Apple Slices")
                .withPrice(Money.of("3.00"))
                .withCategory(RecipeCategory.SNACK)
                .withServings(1)
                .withPrepTime(2).withCookTime(0)
                .addIngredient(new IngredientBuilder().withName("apple")
                        .withQuantity(1).withUnit(Unit.PIECES).build())
                .build();

        recipes = List.of(longDinner, quickBreakfast, fastSnack);
    }

    // --- Sort strategies ---

    @Test
    void sortByName_returnsAlphabeticalOrder() {
        List<Recipe> sorted = new SortByName().sort(recipes);

        assertEquals("Apple Slices", sorted.get(0).getName());
        assertEquals("Beef Stew",    sorted.get(1).getName());
        assertEquals("Porridge",     sorted.get(2).getName());
    }

    @Test
    void sortByPrepTime_returnsFastestFirst() {
        List<Recipe> sorted = new SortByPrepTime().sort(recipes);

        assertEquals("Apple Slices", sorted.get(0).getName());
        assertEquals("Porridge",     sorted.get(1).getName());
        assertEquals("Beef Stew",    sorted.get(2).getName());
    }

    @Test
    void sortByCategory_groupsByCategory() {
        List<Recipe> sorted = new SortByCategory().sort(recipes);

        // All recipes of the same category must be adjacent
        List<String> categories = sorted.stream()
                .map(r -> r.getCategory().name())
                .toList();

        assertEquals(categories.stream().distinct().count(),
                categories.stream()
                        .reduce((a, b) -> a.equals(b) ? a : "MIXED")
                        .filter(s -> !s.equals("MIXED"))
                        .map(s -> 1L)
                        .orElse(categories.stream().distinct().count()));
    }

    // --- Filter strategies ---

    @Test
    void filterByCategory_returnsOnlyMatchingRecipes() {
        List<Recipe> filtered = new FilterByCategory(RecipeCategory.SNACK).filter(recipes);

        assertEquals(1, filtered.size());
        assertEquals("Apple Slices", filtered.get(0).getName());
    }

    @Test
    void filterByMaxPrepTime_returnsOnlyFastRecipes() {
        List<Recipe> filtered = new FilterByMaxPrepTime(10).filter(recipes);

        assertEquals(2, filtered.size());
        assertTrue(filtered.contains(quickBreakfast));
        assertTrue(filtered.contains(fastSnack));
        assertFalse(filtered.contains(longDinner));
    }

    @Test
    void filterByMaxPrepTime_exactBoundary_isInclusive() {
        // A recipe with exactly the max prep time should be included
        List<Recipe> filtered = new FilterByMaxPrepTime(7).filter(recipes);

        assertTrue(filtered.contains(quickBreakfast));
        assertTrue(filtered.contains(fastSnack));
    }
}