package com.goneworlds.core.hermes.server.fallback;

import com.google.inject.Inject;
import com.velocitypowered.api.proxy.ProxyServer;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 05/01/2025
 */

public class RandomFallbackServerService implements FallbackServerService {
    private final ProxyServer proxyServer;

    @Inject
    public RandomFallbackServerService(ProxyServer proxyServer) {
        this.proxyServer = proxyServer;
    }

    @Override
    public @NotNull String findFallbackServer(@NotNull UUID playerId) {
        return this.proxyServer.getAllServers().stream()
                .findFirst()
                .map(registeredServer -> registeredServer.getServerInfo().getName())
                .orElseThrow();
    }
}
