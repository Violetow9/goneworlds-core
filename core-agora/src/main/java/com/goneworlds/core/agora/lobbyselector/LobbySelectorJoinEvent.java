package com.goneworlds.core.agora.lobbyselector;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 28/05/2025
 */

@RequiredArgsConstructor
public class LobbySelectorJoinEvent extends Event {
    private static final HandlerList HANDLER_LIST = new HandlerList();

    @Getter
    private final Player player;

    @Getter
    private final LobbySelectorEntry entry;

    @Getter
    private final LobbySelectorJoinResult result;

    public static HandlerList getHandlerList() {
        return HANDLER_LIST;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLER_LIST;
    }
}
