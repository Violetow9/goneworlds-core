package com.goneworlds.core.bukkit.group.disband;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/09/2025
 */

@RequiredArgsConstructor
@Getter
public class GroupDisbandedEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
    
    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }
}
