package com.goneworlds.core.bukkit.friend.request.accept;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 17/09/2025
 */

@RequiredArgsConstructor
@Getter
public class FriendRequestAcceptedEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();

    private final Player invitee;
    private final String inviterName;

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }


    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }
}
