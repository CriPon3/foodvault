package io.crisp.presentation.command;

import io.crisp.application.port.in.BrowseMenuUseCase;
import io.crisp.domain.Recipe;
import io.crisp.domain.RecipeCategory;
import io.crisp.presentation.ConsoleFormatter;
import io.crisp.strategy.display.MenuItemDisplay;

import java.util.Arrays;
import java.util.List;

import static java.lang.IO.println;

public class BrowseMenuCommand implements ConsoleCommandHandler {
    private final BrowseMenuUseCase service;
    private static final int MAX_NUMBER_OF_ARGUMENTS = 2;

    public BrowseMenuCommand(BrowseMenuUseCase service) {
        this.service = service;
    }

    @Override
    public String command() {
        return "browse";
    }

    @Override
    public void execute(String[] args) {
        if (args.length > MAX_NUMBER_OF_ARGUMENTS) {
            String errorMessage = new ConsoleFormatter().formatError("Invalid number of arguments!");
            println(errorMessage);
            return;
        }

        try {
            List<Recipe> menuItems = args.length == 1
                    ? service.browseMenu()
                    : service.browseMenu(RecipeCategory.valueOf(args[1].toUpperCase()));

            println(new ConsoleFormatter().formatRecipeList(menuItems, new MenuItemDisplay()));
        } catch (IllegalArgumentException e) {
            println(new ConsoleFormatter().formatError("Invalid recipe category! It must be part of: "
                    + Arrays.toString(RecipeCategory.values())));
        }
    }
}
