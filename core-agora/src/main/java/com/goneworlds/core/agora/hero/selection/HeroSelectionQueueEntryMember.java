package com.goneworlds.core.agora.hero.selection;

import com.goneworlds.core.agora.hero.selection.select.SelectHeroPriority;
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
        @NotNull Map<SelectHeroPriority, String> heroSelectionPriorities
) {

    public boolean hasHeroSelectionPriority(@NotNull SelectHeroPriority priority) {
        return this.heroSelectionPriorities.containsKey(priority);
    }

    public void selectHero(
            @NotNull SelectHeroPriority priority,
            @NotNull String heroId
    ) {
        this.heroSelectionPriorities.put(priority, heroId);
    }

    public boolean isReady() {
        if (this.heroSelectionPriorities.isEmpty()) {
            return false;
        }

        return this.heroSelectionPriorities.size() == SelectHeroPriority.values().length;
    }
}
