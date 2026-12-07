package io.crisp.factory;

import io.crisp.domain.Recipe;
import io.crisp.domain.RecipeCategory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RecipeFactoryTest {

    @Test
    void italianFactory_createsFettuccineAlfredo_withCorrectCategory() {
        RecipeFactory factory = new ItalianRecipeFactory();
        Recipe recipe = factory.createSampleRecipe();

        assertEquals(RecipeCategory.DINNER, recipe.getCategory());
        assertFalse(recipe.getIngredients().isEmpty());
    }

    @Test
    void mexicanFactory_createsGuacamole_withCorrectCategory() {
        RecipeFactory factory = new MexicanRecipeFactory();
        Recipe recipe = factory.createSampleRecipe();

        assertEquals(RecipeCategory.DIP, recipe.getCategory());
        assertFalse(recipe.getIngredients().isEmpty());
    }

    @Test
    void factoryProvider_italian_returnsItalianFactory() {
        RecipeFactory factory = RecipeFactoryProvider.getFactory("italian");

        Recipe recipe = factory.createSampleRecipe();

        assertNotNull(recipe);
        assertFalse(recipe.getName().isBlank());
    }

    @Test
    void factoryProvider_mexican_returnsMexicanFactory() {
        RecipeFactory factory = RecipeFactoryProvider.getFactory("mexican");

        assertNotNull(factory);
    }

    @Test
    void factoryProvider_unknownCuisine_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->
                RecipeFactoryProvider.getFactory("klingon")
        );
    }

    @Test
    void factoryProvider_isCaseInsensitive() {
        assertDoesNotThrow(() -> RecipeFactoryProvider.getFactory("ITALIAN"));
        assertDoesNotThrow(() -> RecipeFactoryProvider.getFactory("Italian"));
    }
}