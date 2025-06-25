package com.goneworlds.core.hermes.player.initialserver;

import com.goneworlds.proto.astraeus.server.proxy.bukkit.FindInitialRequest;
import com.goneworlds.proto.astraeus.server.proxy.bukkit.FindInitialResponse;
import com.goneworlds.proto.astraeus.server.proxy.bukkit.ProxyBukkitServiceGrpc;
import com.google.inject.Inject;
import io.grpc.StatusRuntimeException;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

/**
 * Created by Violetow9 (Paquito) on 29/02/2024
 */

public class InitialServerService {
    private static final Logger LOGGER = LoggerFactory.getLogger(InitialServerService.class);

    private final InitialServerMapper initialServerMapper;
    private final ProxyBukkitServiceGrpc.ProxyBukkitServiceBlockingStub proxyBukkitServiceBlockingStub;

    @Inject
    public InitialServerService(
            InitialServerMapper initialServerMapper,
            ProxyBukkitServiceGrpc.ProxyBukkitServiceBlockingStub proxyBukkitServiceBlockingStub
    ) {
        this.initialServerMapper = initialServerMapper;
        this.proxyBukkitServiceBlockingStub = proxyBukkitServiceBlockingStub;
    }

    public @NotNull InitialServer findInitialServer(@NotNull UUID playerId) throws IllegalArgumentException {
        FindInitialRequest request = FindInitialRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();

        try {
            FindInitialResponse response = this.proxyBukkitServiceBlockingStub.findInitial(request);
            InitialServer initialServer = this.initialServerMapper.fromProtoBukkitServer(response.getServer());

            LOGGER.info("Found initial server for player {} - {}", playerId, initialServer);
            return initialServer;
        } catch (StatusRuntimeException e) {
            throw new IllegalArgumentException("Error finding initial server for player " + playerId, e);
        }
    }
}
