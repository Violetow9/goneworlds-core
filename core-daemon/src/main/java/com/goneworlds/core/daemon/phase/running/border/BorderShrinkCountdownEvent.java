package com.goneworlds.core.daemon.phase.running.border;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 5/27/25
 */

@RequiredArgsConstructor
public class BorderShrinkCountdownEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    @Getter
    private final int secondsRemaining;

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }
}

