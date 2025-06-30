package com.goneworlds.core.agora.hero.selection;

import com.goneworlds.core.agora.hero.HeroRepository;
import com.goneworlds.core.bukkit.menu.Menu;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 29/06/2025
 */

public record HeroSelectionMenu(
        @NotNull HeroRepository heroRepository,
        @NotNull HeroSelection heroSelection,
        @NotNull Menu menu
) {

    public void fillHeroes() {

    }

    public void clearHeroes() {
        this.menu.clear();
    }
}
