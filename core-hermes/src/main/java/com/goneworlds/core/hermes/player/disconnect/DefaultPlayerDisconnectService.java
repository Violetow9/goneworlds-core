package com.goneworlds.core.hermes.player.disconnect;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import com.velocitypowered.api.event.connection.DisconnectEvent;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class DefaultPlayerDisconnectService implements PlayerDisconnectService {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultPlayerDisconnectService.class);

    private final PlayerDisconnectStrategy playerDisconnectStrategy;

    @Inject
    public DefaultPlayerDisconnectService(PlayerDisconnectStrategy playerDisconnectStrategy) {
        this.playerDisconnectStrategy = playerDisconnectStrategy;
    }

    @Override
    public void disconnect(@NotNull UUID playerId, DisconnectEvent.@NotNull LoginStatus status) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(status);
        LOGGER.info("Player {} disconnected with status {}", playerId, status);
        this.playerDisconnectStrategy.handlePlayerDisconnect(playerId, status);
    }
}
