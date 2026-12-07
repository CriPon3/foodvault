package io.crisp.presentation;

import io.crisp.domain.Recipe;
import io.crisp.strategy.display.CompactDisplay;
import io.crisp.strategy.display.DetailedDisplay;
import io.crisp.strategy.display.RecipeDisplayStrategy;

import java.util.List;

public class ConsoleFormatter {
    private static final String INFO_MESSAGE_TOKEN = "[INFO]";
    private static final String WARNING_MESSAGE_TOKEN = "[WARNING]";
    private static final String ERROR_MESSAGE_TOKEN = "[ERROR]";

    public String formatRecipeList(List<Recipe> recipes, RecipeDisplayStrategy display) {
        if (recipes.isEmpty())
            return "No recipes found!";

        StringBuilder stringBuilder = new StringBuilder();

        recipes.forEach(r -> stringBuilder
                .append(display.display(r))
                .append("\n")
        );

        return stringBuilder.toString();
    }

    public String formatRecipe(Recipe recipe) {
        return new DetailedDisplay().display(recipe);
    }

    public String formatInfo(String infoMessage) {
        return INFO_MESSAGE_TOKEN + " " + infoMessage;
    }

    public String formatWarning(String warningMessage) {
        return WARNING_MESSAGE_TOKEN + " " + warningMessage;
    }

    public String formatError(String errorMessage) {
        return ERROR_MESSAGE_TOKEN + " " + errorMessage;
    }
}
