package com.goneworlds.core.hermes.bukkitserver;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 12/06/2024
 */

@RequiredArgsConstructor
public class LoggingBukkitServerService implements BukkitServerService {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingBukkitServerService.class);

    private final BukkitServerService delegate;

    @Override
    public void registerServer(@NotNull BukkitServer server) {
        LOGGER.info("Registering server: {}", server.name());
        this.delegate.registerServer(server);
        LOGGER.info("Registered server: {}", server.name());
    }

    @Override
    public void unregisterServer(@NotNull String serverId) {
        LOGGER.info("Unregistering server: {}", serverId);
        this.delegate.unregisterServer(serverId);
        LOGGER.info("Unregistered server: {}", serverId);
    }
}
