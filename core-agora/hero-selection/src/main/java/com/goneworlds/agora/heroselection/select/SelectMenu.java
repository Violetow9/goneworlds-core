package com.goneworlds.agora.heroselection.select;

import com.goneworlds.agora.hero.Hero;
import com.goneworlds.agora.heroselection.HeroSelectionQueueEntryMember;
import com.goneworlds.core.bukkit.api.menu.Menu;
import com.goneworlds.core.bukkit.api.menu.MenuButton;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 10/7/25
 */

public class SelectMenu {

    public void selectHero(
            @NotNull Menu menu,
            @NotNull Hero hero,
            @NotNull HeroSelectionQueueEntryMember member,
            @NotNull SelectPriority priority
    ) {
        menu.set(
                priority.getRow(),
                member.column(),
                MenuButton.of(hero::icon)
        );
    }
}
