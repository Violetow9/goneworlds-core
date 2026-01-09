package com.goneworlds.core.hermes.server.send;

import com.google.inject.Inject;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 05/01/2025
 */

public class ServerSendPlayerService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ServerSendPlayerService.class);
    private final ProxyServer proxyServer;

    @Inject
    public ServerSendPlayerService(ProxyServer proxyServer) {
        this.proxyServer = proxyServer;
    }

    public void sendPlayersToServer(@NotNull List<UUID> playerIds, @NotNull String serverId) {
        RegisteredServer registeredServer = this.proxyServer.getServer(serverId).orElse(null);
        if (registeredServer == null) {
            throw new IllegalArgumentException("Server not found: " + serverId);
        }
        for (UUID playerId : playerIds) {
            Player player = this.proxyServer.getPlayer(playerId).orElse(null);
            if (player == null) {
                LOGGER.warn("Player not found: {}", playerId);
                continue;
            }
            player.createConnectionRequest(registeredServer)
                    .connect()
                    .orTimeout(60, TimeUnit.SECONDS)
                    .whenCompleteAsync((result, throwable) -> {
                        if (throwable != null) {
                            LOGGER.error("Error sending player {} to server {}", playerId, serverId, throwable);
                            return;
                        }
                        switch (result.getStatus()) {
                            case SUCCESS -> LOGGER.info("Successfully sent player {} to server {}", playerId, serverId);
                            case CONNECTION_IN_PROGRESS ->
                                    LOGGER.warn("Connection in progress for player {} to server {}", playerId, serverId);
                            case ALREADY_CONNECTED ->
                                    LOGGER.warn("Player {} is already connected to server {}", playerId, serverId);
                            case CONNECTION_CANCELLED ->
                                    LOGGER.warn("Connection cancelled for player {} to server {}", playerId, serverId);
                            case SERVER_DISCONNECTED ->
                                    LOGGER.warn("Server {} disconnected while sending player {}", serverId, playerId);
                        }
                    });
        }
    }
}
