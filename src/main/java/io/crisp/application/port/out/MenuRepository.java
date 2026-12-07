package io.crisp.application.port.out;

import io.crisp.domain.Menu;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Optional;

public interface MenuRepository {
    void save(Menu menu);
    Optional<Menu> findByDate(LocalDate menuDate);
    Collection<Menu> retrieveAll();
}