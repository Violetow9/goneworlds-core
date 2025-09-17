package com.goneworlds.core.daemon.phase.running.revive.selection;

import com.goneworlds.core.daemon.phase.running.revive.area.ReviveArea;
import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/01/2025
 */

@RequiredArgsConstructor
public class ReviveSelectionEvent extends Event {
    private static final HandlerList HANDLER_LIST = new HandlerList();

    @Getter
    private final ReviveArea area;

    @Getter
    private final GamePlayer initiator;

    @Getter
    private final GamePlayer target;

    public static HandlerList getHandlerList() {
        return HANDLER_LIST;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLER_LIST;
    }
}
