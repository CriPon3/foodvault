package io.crisp.strategy.display;

import io.crisp.domain.Recipe;

public class DetailedDisplay implements RecipeDisplayStrategy {
    @Override
    public String display(Recipe recipe) {
        StringBuilder sb = new StringBuilder();

        sb.append("- - - - - - - - - - - - - - - - - - -");
        sb.append("\n");
        sb.append("[General]");
        sb.append("\n");
        sb.append("\tName: ").append(recipe.getName()).append("\n");
        sb.append("\tDescription: ").append(recipe.getDescription()).append("\n");
        sb.append("\t# of servings: ").append(recipe.getNumberOfServings()).append("\n");
        sb.append("\tCategory: ").append(recipe.getCategory()).append("\n");

        sb.append("[Time]");
        sb.append("\n");
        sb.append("\tTotal time (in minutes): ").append(recipe.totalTimeInMinutes()).append("\n");

        sb.append("[Ingredients]");
        sb.append("\n");

        recipe.getIngredients().forEach(ing -> sb.append("\t").append(ing).append("\n"));

        sb.append("- - - - - - - - - - - - - - - - - - -");
        sb.append("\n");

        return sb.toString();
    }
}
