package io.crisp.presentation.command;

import io.crisp.application.port.in.ManageRecipesUseCase;
import io.crisp.domain.Recipe;
import io.crisp.presentation.ConsoleFormatter;
import io.crisp.strategy.display.CompactDisplay;
import io.crisp.strategy.sort.SortByName;

import java.util.List;

public class ListRecipesCommand implements ConsoleCommandHandler {
    private final ManageRecipesUseCase service;

    public ListRecipesCommand(ManageRecipesUseCase service) {
        this.service = service;
    }

    @Override
    public String command() {
        return "list-recipes";
    }

    @Override
    public void execute(String[] args) {
        List<Recipe> recipes = service.listRecipes(new SortByName()); // method overloading
        IO.println(new ConsoleFormatter().formatRecipeList(recipes, new CompactDisplay()));
    }
}