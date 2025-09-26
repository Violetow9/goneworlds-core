package com.goneworlds.agora.heroselection;

import com.goneworlds.agora.hero.Hero;
import com.goneworlds.agora.heroselection.select.SelectPriority;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record HeroSelectionQueueEntryMember(
        @NotNull UUID id,
        @NotNull String name,
        int column,
        @NotNull Map<SelectPriority, Hero> heroSelectionPriorities
) {

    public boolean isHeroSelected(@NotNull Hero hero) {
        return this.heroSelectionPriorities.containsValue(hero);
    }

    public boolean hasHeroSelectionPriority(@NotNull SelectPriority priority) {
        return this.heroSelectionPriorities.containsKey(priority);
    }

    public void clearSelection() {
        this.heroSelectionPriorities.clear();
    }

    public void selectHero(
            @NotNull SelectPriority priority,
            @NotNull Hero hero
    ) {
        this.heroSelectionPriorities.put(priority, hero);
    }

    public boolean isReady() {
        if (this.heroSelectionPriorities.isEmpty()) {
            return false;
        }

        return this.heroSelectionPriorities.size() == SelectPriority.values().length;
    }
}
