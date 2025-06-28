package com.goneworlds.core.agora.hero.selection.select;

import com.goneworlds.core.agora.hero.Hero;
import com.goneworlds.core.agora.hero.selection.HeroSelection;
import com.goneworlds.core.agora.hero.selection.HeroSelectionQueueEntryMember;
import com.goneworlds.core.bukkit.menu.Menu;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/9/25
 */

@RequiredArgsConstructor
public class SelectHeroEvent extends Event {
    private static final HandlerList HANDLER_LIST = new HandlerList();
    @Getter
    private final HeroSelectionQueueEntryMember queueEntryMember;

    @Getter
    private final Menu menu;

    @Getter
    private final HeroSelection heroSelection;

    @Getter
    private final Hero hero;

    @Getter
    private final SelectHeroPriority priority;

    public static HandlerList getHandlerList() {
        return HANDLER_LIST;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLER_LIST;
    }
}
