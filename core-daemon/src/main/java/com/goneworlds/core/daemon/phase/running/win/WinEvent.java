package com.goneworlds.core.daemon.phase.running.win;

import com.goneworlds.core.daemon.team.Team;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/01/2025
 */

@RequiredArgsConstructor
public class WinEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();

    @Getter
    private final Team winner;

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }
}
