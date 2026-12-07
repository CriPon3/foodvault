package io.crisp.application.port.in;

import io.crisp.domain.Menu;

import java.time.LocalDate;
import java.util.Optional;

// TODO: Realise ISP? -> BrowseMenusUseCase
public interface ManageMenusUseCase {
    void createMenu(String name, LocalDate date);

    void addRecipeToMenu(LocalDate date, String recipeName);

    Optional<Menu> findByDate(LocalDate date);
}
