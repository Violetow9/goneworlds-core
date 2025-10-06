package com.goneworlds.agora.heroselection;

import com.goneworlds.agora.hero.Hero;
import com.goneworlds.agora.hero.HeroRepository;
import com.goneworlds.agora.heroselection.select.SelectMenuButtonAdapter;
import com.goneworlds.agora.heroselection.select.SelectService;
import com.goneworlds.core.bukkit.api.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuEntry;
import com.goneworlds.core.bukkit.menu.MenuSlot;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 29/06/2025
 */

public class HeroSelectionFiller {
    private static final MenuSlot TOP_CORNER = MenuSlot.of(7, 2);
    private static final MenuSlot BOTTOM_CORNER = MenuSlot.of(8, 6);

    private final HeroRepository heroRepository;
    private final SelectService selectService;

    @Inject
    public HeroSelectionFiller(
            HeroRepository heroRepository,
            SelectService selectService
    ) {
        this.heroRepository = heroRepository;
        this.selectService = selectService;
    }

    public void fillHeroes(@NotNull Menu buttons, @NotNull HeroSelection heroSelection) {
        List<Hero> heroes = heroRepository.getAll();
        if (heroes.isEmpty()) {
            return;
        }

        int startRow = TOP_CORNER.row();
        int startCol = TOP_CORNER.col();
        int endRow = BOTTOM_CORNER.row();
        int endCol = BOTTOM_CORNER.col();

        int cols = endCol - startCol + 1;
        int totalSlots = (endRow - startRow + 1) * cols;
        int limit = Math.min(heroes.size(), totalSlots);

        for (int i = 0; i < limit; i++) {
            int row = startRow + (i / cols);
            int col = startCol + (i % cols);

            MenuSlot slot = MenuSlot.of(row, col);
            Hero hero = heroes.get(i);

            buttons.set(
                    slot.row(),
                    slot.col(),
                    new SelectMenuButtonAdapter(
                            this.selectService,
                            menu,
                            heroSelection,
                            hero
                    )
            );
        }
    }

    public void clearHeroes(@NotNull MenuEntry menuEntry) {
        int startRow = TOP_CORNER.row();
        int startCol = TOP_CORNER.col();
        int endRow = BOTTOM_CORNER.row();
        int endCol = BOTTOM_CORNER.col();

        for (int row = startRow; row <= endRow; row++) {
            for (int col = startCol; col <= endCol; col++) {
                MenuSlot slot = MenuSlot.of(row, col);
                menuEntry.remove(slot.row(), slot.col());
            }
        }
    }
}
