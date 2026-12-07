package io.crisp.domain;

import java.time.LocalDate;
import java.util.*;

public record Menu(String name, LocalDate date, List<Recipe> recipes) {
    public Menu(String name, LocalDate date, List<Recipe> recipes) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank!");
        }

        this.name = Objects.requireNonNull(name, "Name cannot be null!");
        this.date = Objects.requireNonNull(date, "Date cannot be null!");
        this.recipes = new ArrayList<>(Objects.requireNonNull(recipes, "Recipes cannot be null!"));
    }

    @Override
    public List<Recipe> recipes() {
        return Collections.unmodifiableList(recipes);
    }

    public void addRecipe(Recipe recipe) {
        recipes.add(recipe);
    }

    public void removeRecipe(String recipeName) {
        recipes.removeIf((Recipe rcp) -> rcp.getName()
                .equalsIgnoreCase(recipeName.trim()));
    }

    /**
     * @see <a href=
     * "https://docs.oracle.com/en/java/javase/21/docs/api///java.base/java/util/stream/package-summary.html#StreamOps">
     * Java Streams Documentation</a>
     */
    public int totalTimeInMinutes() {
        return recipes.stream()
                .mapToInt(Recipe::totalTimeInMinutes)
                .sum();
    }
}