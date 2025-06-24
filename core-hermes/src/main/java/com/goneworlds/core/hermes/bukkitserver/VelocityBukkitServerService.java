package com.goneworlds.core.hermes.bukkitserver;

import com.google.inject.Inject;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import com.velocitypowered.api.proxy.server.ServerInfo;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 12/06/2024
 */

public class VelocityBukkitServerService implements BukkitServerService {
    private static final Logger LOGGER = LoggerFactory.getLogger(VelocityBukkitServerService.class);

    private final ProxyServer proxyServer;
    private final BukkitServerMapper bukkitServerMapper;

    @Inject
    public VelocityBukkitServerService(
            ProxyServer proxyServer,
            BukkitServerMapper bukkitServerMapper
    ) {
        this.proxyServer = proxyServer;
        this.bukkitServerMapper = bukkitServerMapper;
    }

    @Override
    public void registerServer(@NotNull BukkitServer server) {
        ServerInfo serverInfo = this.bukkitServerMapper.toServerInfo(server);
        this.proxyServer.registerServer(serverInfo);
        LOGGER.info("Server {} registered at address {} and port {}",
                server.name(), server.address(), server.port()
        );
    }

    @Override
    public void unregisterServer(@NotNull String serverId) {
        RegisteredServer registeredServer = this.proxyServer.getServer(serverId).orElse(null);
        if (registeredServer == null) {
            LOGGER.warn("Server {} was not registered ", serverId);
            return;
        }

        this.proxyServer.unregisterServer(registeredServer.getServerInfo());
    }
}
