package io.crisp.strategy.sort;

import io.crisp.domain.Recipe;

import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public class SortByPrepTime implements RecipeSortStrategy {
    /**
     * @see <a href=
     * "https://docs.oracle.com/javase/8/docs/api/java/util/stream/Stream.html#sorted--">
     * Java Streams sorted() function</a>
     */
    @Override
    public List<Recipe> sort(List<Recipe> recipes) {
        Function<Recipe, Integer> sortKey = Recipe::totalTimeInMinutes;
        return recipes.stream()
                .sorted(Comparator.comparing(sortKey))
                .toList();
    }
}
