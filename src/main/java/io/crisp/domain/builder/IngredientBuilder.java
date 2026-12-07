package io.crisp.domain.builder;

import io.crisp.domain.Ingredient;
import io.crisp.domain.Unit;

public class IngredientBuilder {
    private String name;
    private double quantity;
    private Unit unit;

    public IngredientBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public IngredientBuilder withQuantity(double quantity) {
        this.quantity = quantity;
        return this;
    }

    public IngredientBuilder withUnit(Unit unit) {
        this.unit = unit;
        return this;
    }

    private void validate() {
        if (name == null || this.name.isBlank()) {
            throw new IllegalStateException("Ingredient name is required");
        }

        if (quantity <= 0) {
            throw new IllegalStateException("Ingredient quantity must be positive");
        }

        if (unit == null) {
            throw new IllegalStateException("Ingredient unit is required");
        }
    }

    public Ingredient build() {
        validate();
        return new Ingredient(name, quantity, unit);
    }
}
