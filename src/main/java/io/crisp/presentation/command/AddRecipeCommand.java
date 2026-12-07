package io.crisp.presentation.command;

import io.crisp.application.port.in.ManageRecipesUseCase;
import io.crisp.domain.Money;
import io.crisp.domain.RecipeCategory;
import io.crisp.domain.builder.RecipeBuilder;
import io.crisp.presentation.ConsoleFormatter;

import static java.lang.IO.println;

public class AddRecipeCommand implements ConsoleCommandHandler {
    private static final int NUMBER_OF_ARGUMENTS = 7;
    private final ManageRecipesUseCase service;

    public AddRecipeCommand(ManageRecipesUseCase service) {
        this.service = service;
    }

    @Override
    public String command() {
        return "add-recipe";
    }

    /**
     * @param args expects args[1]=name, args[2]=category, args[3]=servings, args[4]=prepTime, args[5]=cookTime
     */
    @Override
    public void execute(String[] args) {
        try {
            ConsoleFormatter formatter = new ConsoleFormatter();

            if (args.length != NUMBER_OF_ARGUMENTS) {
                println(formatter.formatError("Invalid # of arguments!"));
                return;
            }

            service.addRecipe(new RecipeBuilder()
                    .withName(args[1])
                    .withPrice(Money.of(args[2]))
                    .withCategory(RecipeCategory.valueOf(args[3].toUpperCase()))
                    .withServings(Integer.parseInt(args[4]))
                    .withPrepTime(Integer.parseInt(args[5]))
                    .withCookTime(Integer.parseInt(args[6]))
                    .build());

            println(formatter.formatInfo("The recipe has been added!"));
        } catch (IllegalArgumentException e) {
            println(e.getMessage());
        }
    }
}