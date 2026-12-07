package io.crisp.strategy.display;

import io.crisp.domain.Recipe;

public class MenuItemDisplay implements RecipeDisplayStrategy {
    private static final int MENU_ITEM_WIDTH = 32;
    /// This padding accounts for the spaces between the recipe name, dots and the price.
    private static final int PADDING = 2;
    private static final String EMPTY_SPACE_TOKEN = " ";

    @Override
    public String display(Recipe recipe) {
        StringBuilder sb = new StringBuilder();
        String name = recipe.getName();
        String price = recipe.getPrice().format();
        int numberOfDots = MENU_ITEM_WIDTH - (name.length() + price.length() + PADDING);

        sb
                .append(name)
                .append(EMPTY_SPACE_TOKEN)
                .repeat(".", Math.max(0, numberOfDots))
                .append(EMPTY_SPACE_TOKEN)
                .append(price)
        ;

        return sb.toString();
    }
}
