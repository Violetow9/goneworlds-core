package com.goneworlds.agora.heroselection;

import com.goneworlds.agora.hero.Hero;
import com.goneworlds.agora.heroselection.select.SelectPriority;
import com.goneworlds.core.bukkit.api.menu.Menu;
import com.goneworlds.core.bukkit.api.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuSlotConverter;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 29/06/2025
 */

public record HeroSelectionMenu(
        @NotNull HeroSelection heroSelection,
        @NotNull MenuSlotConverter slotConverter,
        @NotNull Menu menu
) {

    public void select(
            @NotNull HeroSelectionQueueEntryMember member,
            @NotNull Hero hero,
            @NotNull SelectPriority priority
    ) {
        this.menu.set(
                priority.getRow(),
                member.column(),
                MenuButton.of(

                )
        );
    }

    public void fillHeroes() {

    }
}
