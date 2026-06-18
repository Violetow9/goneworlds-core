package com.goneworlds.core.daemon.border;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 5/27/25
 */

@RequiredArgsConstructor
@Getter
public class BorderShrinkCountdownEvent extends Event {
    private static final HandlerList HANDLER_LIST = new HandlerList();

    private final int secondsRemaining;

    public static HandlerList getHandlerList() {
        return HANDLER_LIST;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLER_LIST;
    }
}

