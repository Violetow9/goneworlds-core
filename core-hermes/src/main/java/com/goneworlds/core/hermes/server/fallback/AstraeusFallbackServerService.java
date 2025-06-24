package com.goneworlds.core.hermes.server.fallback;

import com.goneworlds.proto.astraeus.server.proxy.bukkit.FindFallbackRequest;
import com.goneworlds.proto.astraeus.server.proxy.bukkit.FindFallbackResponse;
import com.goneworlds.proto.astraeus.server.proxy.bukkit.ProxyBukkitServiceGrpc;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 05/01/2025
 */

public class AstraeusFallbackServerService implements FallbackServerService {
    private final ProxyBukkitServiceGrpc.ProxyBukkitServiceBlockingStub proxyBukkitServiceBlockingStub;

    @Inject
    public AstraeusFallbackServerService(
            ProxyBukkitServiceGrpc.ProxyBukkitServiceBlockingStub proxyBukkitServiceBlockingStub
    ) {
        this.proxyBukkitServiceBlockingStub = proxyBukkitServiceBlockingStub;
    }

    @Override
    public @NotNull String findFallbackServer(@NotNull UUID playerId) {
        FindFallbackRequest request = FindFallbackRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();
        FindFallbackResponse response = this.proxyBukkitServiceBlockingStub.findFallback(request);
        return response.getServerId();
    }
}
