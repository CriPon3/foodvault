package io.crisp.infrastructure.logging;

import io.crisp.application.RecipeService;
import io.crisp.domain.*;
import io.crisp.infrastructure.persistence.InMemoryRecipeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RecipeAuditLogTest {

    private RecipeService service;
    private RecipeAuditLog auditLog;
    private Recipe cheeseburger;

    @BeforeEach
    void setUp() {
        service = new RecipeService(new InMemoryRecipeRepository());
        auditLog = new RecipeAuditLog();
        service.registerListener(auditLog);

        cheeseburger = new Recipe("Cheeseburger", "Cheesy", Money.of("2.5"),
                List.of(new Ingredient("bun", 2, Unit.PIECES)),
                2, 10, 5, RecipeCategory.DINNER);
    }

    @Test
    void addRecipe_notifiesRegisteredListener() {
        service.addRecipe(cheeseburger);

        assertEquals(1, auditLog.getLog().size());
    }

    @Test
    void addRecipe_logEntryContainsRecipeName() {
        service.addRecipe(cheeseburger);

        assertTrue(auditLog.getLog().getFirst().contains("Cheeseburger"));
    }

    @Test
    void multipleRecipes_allLogged() {
        Recipe tacos = new Recipe("Tacos", "Spicy", Money.of("4.5"),
                List.of(new Ingredient("tortilla", 3, Unit.PIECES)),
                2, 10, 5, RecipeCategory.DINNER);

        service.addRecipe(cheeseburger);
        service.addRecipe(tacos);

        assertEquals(2, auditLog.getLog().size());
    }

    @Test
    void getLog_returnsUnmodifiableList() {
        service.addRecipe(cheeseburger);

        assertThrows(UnsupportedOperationException.class,
                () -> auditLog.getLog().add("hack"));
    }
}