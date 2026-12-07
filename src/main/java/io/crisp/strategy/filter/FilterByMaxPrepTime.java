package io.crisp.strategy.filter;

import io.crisp.domain.Recipe;

import java.util.List;

public class FilterByMaxPrepTime implements RecipeFilterStrategy {

    private final int maxMinutes;
    public FilterByMaxPrepTime(int maxMinutes) {
        this.maxMinutes = maxMinutes;
    }

    /**
     * @see <a href=
     * "https://docs.oracle.com/javase/8/docs/api/java/util/stream/Stream.html#filter-java.util.function.Predicate-">
     * Java Streams filter() function</a>
     */
    @Override
    public List<Recipe> filter(List<Recipe> recipes) {
        return recipes.stream()
                .filter(r -> r.totalTimeInMinutes() <= maxMinutes)
                .toList();
    }
}
