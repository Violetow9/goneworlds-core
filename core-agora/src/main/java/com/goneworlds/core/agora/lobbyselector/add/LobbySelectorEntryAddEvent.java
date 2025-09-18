package com.goneworlds.core.agora.lobbyselector.add;

import com.goneworlds.core.agora.lobbyselector.LobbySelectorEntry;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/09/2025
 */

@RequiredArgsConstructor
@Getter
public class LobbySelectorEntryAddEvent extends Event {
    private static final HandlerList HANDLER_LIST = new HandlerList();
    private final LobbySelectorEntry entry;

    public static HandlerList getHandlerList() {
        return HANDLER_LIST;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLER_LIST;
    }
}
