package io.crisp.domain;

/**
 * Represents an ingredient in a recipe or item.
 *
 * @param name Ingredient name (e.g., "chicken").
 * @param quantity Ingredient quantity (e.g., 250).
 * @param unit Ingredient unit (e.g. gram).
 */
public record Ingredient(String name, double quantity, Unit unit) {

    public Ingredient {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("\"Name\" must be a non-empty string!");
        }
        if (quantity <= 0){
            throw new IllegalArgumentException("\"Quantity\" must be positive!");
        }
    }

    @Override
    public String toString() {
        return "%s - %.1f %s".formatted(name, quantity, unit.toString().toLowerCase());
    }
}
