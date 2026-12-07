package io.crisp.infrastructure.logging;

import io.crisp.application.RecipeEventListener;
import io.crisp.domain.Recipe;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RecipeAuditLog implements RecipeEventListener {

    private final List<String> logEntries = new ArrayList<>();

    public void onRecipeAdded(Recipe recipe) {
        logEntries.add("[%s] \"%s\" was added."
                .formatted(LocalDateTime.now(), recipe.getName()));
    }

    /**
     * @return an unmodifiable view of the log entries
     */
    public List<String> getLog() {
        return Collections.unmodifiableList(logEntries);
    }
}
