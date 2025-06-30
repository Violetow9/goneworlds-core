package com.goneworlds.core.agora.hero.selection;

import com.goneworlds.core.agora.hero.Hero;
import com.goneworlds.core.agora.hero.HeroRepository;
import com.goneworlds.core.agora.hero.selection.select.SelectHeroButtonAdapter;
import com.goneworlds.core.agora.hero.selection.select.SelectHeroService;
import com.goneworlds.core.bukkit.menu.Menu;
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
    private final SelectHeroService selectHeroService;

    @Inject
    public HeroSelectionFiller(
            HeroRepository heroRepository,
            SelectHeroService selectHeroService
    ) {
        this.heroRepository = heroRepository;
        this.selectHeroService = selectHeroService;
    }

    public void fillHeroes(@NotNull Menu menu, @NotNull HeroSelection heroSelection) {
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

            menu.set(slot.row(),
                    slot.col(),
                    new SelectHeroButtonAdapter(
                            selectHeroService,
                            menu,
                            heroSelection,
                            hero
                    )
            );
        }
    }

    public void clearHeroes(@NotNull Menu menu) {
        int startRow = TOP_CORNER.row();
        int startCol = TOP_CORNER.col();
        int endRow = BOTTOM_CORNER.row();
        int endCol = BOTTOM_CORNER.col();

        for (int row = startRow; row <= endRow; row++) {
            for (int col = startCol; col <= endCol; col++) {
                MenuSlot slot = MenuSlot.of(row, col);
                menu.remove(slot.row(), slot.col());
            }
        }
    }
}
