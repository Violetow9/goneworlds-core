package com.goneworlds.agora.heroselection.clear;

import com.goneworlds.agora.heroselection.HeroSelectionQueueEntryMember;
import com.goneworlds.agora.heroselection.select.SelectPriority;
import com.goneworlds.core.bukkit.api.menu.Menu;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/28/25
 */

public class ClearMenu {

    public void clear(@NotNull Menu menu, @NotNull HeroSelectionQueueEntryMember member) {
        for (SelectPriority priority : member.heroSelectionPriorities().keySet()) {
            menu.remove(priority.getRow(), member.column());
        }
    }
}
