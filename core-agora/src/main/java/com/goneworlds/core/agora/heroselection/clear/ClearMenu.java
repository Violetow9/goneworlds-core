package com.goneworlds.core.agora.heroselection.clear;

import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntry;
import com.goneworlds.core.bukkit.menu.Menu;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/28/25
 */

public class ClearMenu {

    public void clear(@NotNull Menu menu, @NotNull HeroSelectionQueueEntry.Member member) {
        for (int i = 1; i < member.selectedHeroes().size(); i++) {
            menu.remove(i, member.column());
        }
    }
}
