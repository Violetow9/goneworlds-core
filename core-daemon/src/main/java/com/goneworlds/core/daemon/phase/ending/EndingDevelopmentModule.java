package com.goneworlds.core.daemon.phase.ending;

import com.google.inject.AbstractModule;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;
import java.util.UUID;

/**
 * Created by Violetow9 on 10/01/2026
 */

public class EndingDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(EndingLobbyTeleporter.class).toInstance(new EndingLobbyTeleporter() {
            private static final Logger LOGGER = LoggerFactory.getLogger("LoggingEndingLobbyTeleporter");

            @Override
            public void teleportPlayersToLobby(@NotNull Set<UUID> playerIds) {
                LOGGER.info("Teleporting players to lobby: {}", playerIds);
            }
        });
    }
}
