package com.goneworlds.core.agora.heroselection.select;

import com.goneworlds.core.agora.hero.Hero;
import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntry;
import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuButton;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 10/7/25
 */

public class SelectMenu {

    public void selectHero(
            @NotNull Menu menu,
            @NotNull Hero hero,
            @NotNull HeroSelectionQueueEntry.Member member,
            @NotNull SelectPriority priority
    ) {
        menu.set(
                priority.getRow(),
                member.column(),
                MenuButton.of(hero::icon)
        );
    }
}
