package com.goneworlds.core.agora.lobbyselector;

import com.goneworlds.proto.astraeus.server.lobby.selector.JoinRequest;
import com.goneworlds.proto.astraeus.server.lobby.selector.JoinResponse;
import com.goneworlds.proto.astraeus.server.lobby.selector.LobbySelectorServiceGrpc;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 09/01/2025
 */

public class AstraeusLobbySelectorJoinStrategy implements LobbySelectorJoinStrategy {
    private final LobbySelectorServiceGrpc.LobbySelectorServiceBlockingStub lobbySelectorServiceBlockingStub;

    @Inject
    public AstraeusLobbySelectorJoinStrategy(
            LobbySelectorServiceGrpc.LobbySelectorServiceBlockingStub lobbySelectorServiceBlockingStub
    ) {
        this.lobbySelectorServiceBlockingStub = lobbySelectorServiceBlockingStub;
    }

    @Override
    public @NotNull LobbySelectorJoinResult joinLobby(@NotNull UUID playerId, @NotNull String serverId) {
        JoinRequest request = JoinRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .setServerId(serverId)
                .build();
        JoinResponse response = this.lobbySelectorServiceBlockingStub.join(request);
        return switch (response.getResponseCase()) {
            case LOBBY_IS_FULL -> LobbySelectorJoinResult.LOBBY_IS_FULL;
            case LOBBY_NO_LONGER_EXISTS -> LobbySelectorJoinResult.LOBBY_NO_LONGER_EXISTS;
            case SUCCESS -> LobbySelectorJoinResult.ALLOWED;
            default -> throw new IllegalStateException("Unknown response");
        };
    }
}
