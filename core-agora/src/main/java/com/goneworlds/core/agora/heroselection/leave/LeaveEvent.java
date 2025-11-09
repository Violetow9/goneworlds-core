package com.goneworlds.core.agora.heroselection.leave;

import com.goneworlds.core.bukkit.player.PlayerProfile;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 09/11/2025
 */

@RequiredArgsConstructor
@Getter
public class LeaveEvent extends Event {
    private static final HandlerList HANDLER_LIST = new HandlerList();

    private final Player targetPlayer;
    private final PlayerProfile targetProfile;
    private final PlayerProfile leaverProfile;

    public static HandlerList getHandlerList() {
        return HANDLER_LIST;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLER_LIST;
    }
}
