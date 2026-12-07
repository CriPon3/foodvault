package io.crisp.infrastructure.persistence;

import io.crisp.application.port.out.MenuRepository;
import io.crisp.domain.Menu;

import java.time.LocalDate;
import java.util.*;

public class InMemoryMenuRepository implements MenuRepository {

    private final Map<LocalDate, Menu> menus;

    public InMemoryMenuRepository() {
        this.menus = new HashMap<>();
    }

    @Override
    public void save(Menu menu) {
        menus.put(Objects.requireNonNull(menu.date()), menu);
    }

    /**
     * @see <a href=
     * "https://docs.oracle.com/javase/8/docs/api/java/util/Optional.html">
     * Java Optional Class Documentation</a>
     */
    @Override
    public Optional<Menu> findByDate(LocalDate menuDate) {
        return Optional.ofNullable(menus.get(menuDate));
    }

    @Override
    public List<Menu> retrieveAll() {
        return menus.values()
                .stream()
                .toList();
    }
}