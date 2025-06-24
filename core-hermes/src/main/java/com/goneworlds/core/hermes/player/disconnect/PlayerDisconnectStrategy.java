package com.goneworlds.core.hermes.player.disconnect;

import com.velocitypowered.api.event.connection.DisconnectEvent;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 18/01/2025
 */

public interface PlayerDisconnectStrategy {
    void handlePlayerDisconnect(@NotNull UUID playerId, @NotNull DisconnectEvent.LoginStatus reason);
}
