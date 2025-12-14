package com.goneworlds.agora.heroselection;

import com.goneworlds.agora.hero.Hero;
import com.goneworlds.core.bukkit.player.PlayerProfile;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 21/11/2025
 */

public record HeroSelectionMember(
        @NotNull PlayerProfile profile,
        @NotNull List<Hero> selectedHeroes,
        int column
) {

    public boolean isHeroSelected(@NotNull Hero hero) {
        return this.selectedHeroes.contains(hero);
    }

    public boolean isSelectionFull(int maxSelections) {
        return this.selectedHeroes.size() >= maxSelections;
    }

    public void clearSelection() {
        this.selectedHeroes.clear();
    }

    public void selectHero(@NotNull Hero hero) {
        this.selectedHeroes.add(hero);
    }
}
