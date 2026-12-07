package io.crisp.presentation.command;

import java.util.List;

import static java.lang.IO.println;

public class HelpCommand implements ConsoleCommandHandler {
    private final List<ConsoleCommandHandler> handlers;

    public HelpCommand(List<ConsoleCommandHandler> handlers) {
        this.handlers = handlers;
    }

    @Override
    public String command() {
        return "help";
    }

    /**
     * @param args intentionally ignored — help() needs no arguments
     */
    @Override
    public void execute(String[] args) {
        if (handlers.isEmpty()) {
            println("No commands found!");
        }

        println("The following commands are available:");
        handlers.forEach(h -> println(h.command()));
    }
}