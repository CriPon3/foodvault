package io.crisp.presentation;

import io.crisp.presentation.command.ConsoleCommandHandler;
import io.crisp.utils.StringUtils;

import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class ConsoleRouter {
    private final List<ConsoleCommandHandler> handlers;
    public ConsoleRouter(List<ConsoleCommandHandler> handlers) {
        this.handlers = handlers;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        ConsoleFormatter formatter = new ConsoleFormatter();

        while (true) {
            IO.print("> ");
            String line = scanner.nextLine();

            if (StringUtils.sanitize(line).equals("exit")) break;

            String[] parts = line.split("\\s+");
            String keyword = parts[0];

            Predicate<ConsoleCommandHandler> matchingCommands =
                    h -> h.command().equals(keyword);
            // comparable to "Action<T>" delegate in C#
            Consumer<ConsoleCommandHandler> performAction =
                    h -> h.execute(parts);
            Runnable logErrorIfCommandUnknown =
                    () -> IO.println(formatter.formatError("Unknown command: " + keyword));

            handlers.stream()
                    .filter(matchingCommands)
                    .findFirst()
                    .ifPresentOrElse(performAction, logErrorIfCommandUnknown);
        }

        scanner.close();
    }
}