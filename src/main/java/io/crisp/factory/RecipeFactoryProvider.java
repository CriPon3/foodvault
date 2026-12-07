package io.crisp.factory;

public class RecipeFactoryProvider {
    public static RecipeFactory getFactory(String recipeType) {
        return switch (recipeType.trim().toUpperCase()) {
            case "ITALIAN" -> new ItalianRecipeFactory();
            case "MEXICAN" -> new MexicanRecipeFactory();
            case "AMERICAN" -> new AmericanRecipeFactory();
            default -> throw new IllegalArgumentException("Unknown recipe type: " + recipeType);
        };
    }
}
