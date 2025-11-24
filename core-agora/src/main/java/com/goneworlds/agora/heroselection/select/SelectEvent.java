package com.goneworlds.agora.heroselection.select;

import com.goneworlds.agora.hero.Hero;
import com.goneworlds.agora.heroselection.HeroSelectionMember;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/26/25
 */

@RequiredArgsConstructor
@Getter
public class SelectEvent extends Event {
    private static final HandlerList HANDLER_LIST = new HandlerList();

    private final Player player;
    private final HeroSelectionMember member;
    private final Hero hero;
    private final SelectPriority selectPriority;

    public static HandlerList getHandlerList() {
        return HANDLER_LIST;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLER_LIST;
    }
}
