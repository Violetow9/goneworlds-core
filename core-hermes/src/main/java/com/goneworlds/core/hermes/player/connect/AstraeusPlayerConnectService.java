package com.goneworlds.core.hermes.player.connect;

import com.goneworlds.core.common.server.ServerId;
import com.goneworlds.proto.astraeus.player.ConnectRequest;
import com.goneworlds.proto.astraeus.player.ConnectResponse;
import com.goneworlds.proto.astraeus.player.PlayerServiceGrpc;
import com.google.inject.Inject;
import com.velocitypowered.api.event.ResultedEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 (Paquito) on 02/05/2024
 */

public class AstraeusPlayerConnectService implements PlayerConnectService {
    private final String serverId;
    private final PlayerServiceGrpc.PlayerServiceBlockingStub playerServiceBlockingStub;

    @Inject
    public AstraeusPlayerConnectService(@ServerId String serverId,
                                        PlayerServiceGrpc.PlayerServiceBlockingStub playerServiceBlockingStub) {
        this.serverId = serverId;
        this.playerServiceBlockingStub = playerServiceBlockingStub;
    }

    @Override
    public @NotNull ResultedEvent.ComponentResult connect(@NotNull UUID playerId, @NotNull String playerName, @NotNull String address) {
        ConnectRequest request = ConnectRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .setPlayerName(playerName)
                .setPlayerIpAddress(address)
                .setProxyId(this.serverId)
                .build();

        try {
            ConnectResponse response = this.playerServiceBlockingStub.connect(request);
            switch (response.getResponseCase()) {
                case ALLOWED -> {
                    return ResultedEvent.ComponentResult.allowed();
                }
                case USER_PUNISHED -> {
                    Component bannedMessage = Component.text("You are permanently banned from this server!", NamedTextColor.RED)
                            .decorate(TextDecoration.BOLD)
                            .append(Component.text("\n\n"));
                    return ResultedEvent.ComponentResult.denied(bannedMessage);
                }
                case SERVER_FULL -> {
                    return ResultedEvent.ComponentResult.denied(Component.text("Server full"));
                }
                case UNDER_MAINTENANCE -> {
                    return ResultedEvent.ComponentResult.denied(Component.text("Server currently under maintenance", NamedTextColor.RED));
                }
                case RESPONSE_NOT_SET -> throw new IllegalArgumentException("Response not set");
                default -> throw new IllegalArgumentException("Unknown response");
            }
        } catch (Exception e) {
            return ResultedEvent.ComponentResult.denied(Component.text("Internal error " + e.getMessage()));
        }
    }
}
