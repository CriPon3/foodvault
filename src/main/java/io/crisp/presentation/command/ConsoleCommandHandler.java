package io.crisp.presentation.command;

public interface ConsoleCommandHandler {
    // the keyword this handler responds to, e.g. "add-recipe"
    String command();
    // called when the user types this command
    void execute(String[] args);
}