package com.goneworlds.core.bukkit.friend.request.decline;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/09/2025
 */

@RequiredArgsConstructor
@Getter
public class FriendRequestDeclinedEvent extends Event {
    @Getter
    private static final HandlerList HANDLER_LIST = new HandlerList();

    private final Player invitee;

    private final String inviterName;

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLER_LIST;
    }
}
