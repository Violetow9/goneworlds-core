package com.goneworlds.core.daemon.phase;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 29/05/2025
 */

@RequiredArgsConstructor
public class PhaseStartEvent extends Event {
    private static final HandlerList HANDLER_LIST = new HandlerList();

    @Getter
    private final Phase phase;

    public static HandlerList getHandlerList() {
        return HANDLER_LIST;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLER_LIST;
    }
}
