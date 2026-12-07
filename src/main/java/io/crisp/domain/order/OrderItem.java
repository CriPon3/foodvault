package io.crisp.domain.order;

import io.crisp.domain.Money;
import io.crisp.domain.Recipe;

import java.util.Objects;

public record OrderItem(Recipe recipe, int quantity) {
    public OrderItem {
        Objects.requireNonNull(recipe, "Recipe must be provided!");

        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be positive!");
        }
    }

    public Money subtotal() {
        return recipe.getPrice().times(quantity);
    }
}
