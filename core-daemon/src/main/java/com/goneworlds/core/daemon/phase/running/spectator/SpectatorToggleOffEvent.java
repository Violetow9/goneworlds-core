package com.goneworlds.core.daemon.phase.running.spectator;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 03/01/2025
 */

@RequiredArgsConstructor
public class SpectatorToggleOffEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    @Getter
    private final UUID playerId;

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }
}
