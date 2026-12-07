package io.crisp.presentation.command;

import io.crisp.application.port.in.ManageMenusUseCase;
import io.crisp.domain.Menu;
import io.crisp.presentation.ConsoleFormatter;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Optional;
import java.util.function.Consumer;

import static java.lang.IO.println;

public class ShowMenuCommand implements ConsoleCommandHandler {
    private final ManageMenusUseCase service;

    public ShowMenuCommand(ManageMenusUseCase service) {
        this.service = service;
    }

    @Override
    public String command() {
        return "show-menu";
    }

    @Override
    public void execute(String[] args) {
        try {
            ConsoleFormatter formatter = new ConsoleFormatter();
            LocalDate menuDate = LocalDate.parse(args[1]);
            Optional<Menu> menu = service.findByDate(menuDate);
            Consumer<Menu> printMenu = m -> println("%s (%s)".formatted(m.name(), m.date()));
            Runnable noMenuFound = () -> println(formatter.formatError("No menu found for " + menuDate));

            menu.ifPresentOrElse(printMenu, noMenuFound);
        } catch (DateTimeParseException e) {
            println(new ConsoleFormatter().formatError("Invalid date format. Expected:  YYYY-MM-DD"));
        } catch (ArrayIndexOutOfBoundsException e) {
            println(new ConsoleFormatter().formatError(e.getMessage()));
        }
    }
}