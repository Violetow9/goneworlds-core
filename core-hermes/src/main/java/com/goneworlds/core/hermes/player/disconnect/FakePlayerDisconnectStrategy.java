package com.goneworlds.core.hermes.player.disconnect;

import com.velocitypowered.api.event.connection.DisconnectEvent;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 02/12/2024
 */

public class FakePlayerDisconnectStrategy implements PlayerDisconnectStrategy {

    @Override
    public void handlePlayerDisconnect(@NotNull UUID playerId, DisconnectEvent.@NotNull LoginStatus reason) {
        // Do nothing
    }
}
