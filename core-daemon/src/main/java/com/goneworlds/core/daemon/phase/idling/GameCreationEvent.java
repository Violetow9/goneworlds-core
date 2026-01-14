package com.goneworlds.core.daemon.phase.idling;

import com.goneworlds.core.daemon.team.Team;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@RequiredArgsConstructor
@Getter
public class GameCreationEvent extends Event {
    private static final HandlerList HANDLER_LIST = new HandlerList();
    
    private final List<Team> teams;

    public static HandlerList getHandlerList() {
        return HANDLER_LIST;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLER_LIST;
    }
}
