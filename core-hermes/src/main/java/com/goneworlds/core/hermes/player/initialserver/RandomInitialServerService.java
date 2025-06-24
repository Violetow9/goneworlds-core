package com.goneworlds.core.hermes.player.initialserver;

import com.google.inject.Inject;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 02/12/2024
 */

public class RandomInitialServerService implements InitialServerService {
    private final ProxyServer proxyServer;

    @Inject
    public RandomInitialServerService(ProxyServer proxyServer) {
        this.proxyServer = proxyServer;
    }

    @Override
    public @NotNull InitialServer findInitialServer(@NotNull UUID playerId) throws IllegalArgumentException {
        RegisteredServer server = this.proxyServer.getAllServers().stream()
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No servers available"));
        
        return new InitialServer(
                server.getServerInfo().getName(),
                server.getServerInfo().getAddress().getHostString(),
                server.getServerInfo().getAddress().getPort()
        );
    }
}
