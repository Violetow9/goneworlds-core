package com.goneworlds.core.hermes.player.disconnect;

import com.velocitypowered.api.event.connection.DisconnectEvent;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 (Paquito) on 3/1/24
 */

public interface PlayerDisconnectService {
    void disconnect(@NotNull UUID playerId, @NotNull DisconnectEvent.LoginStatus status);
}
