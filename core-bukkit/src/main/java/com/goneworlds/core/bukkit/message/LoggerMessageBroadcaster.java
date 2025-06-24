package com.goneworlds.core.bukkit.message;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 15/02/2025
 */

public class LoggerMessageBroadcaster implements MessageBroadcaster {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoggerMessageBroadcaster.class);

    @Override
    public void broadcastMessage(@NotNull Component message) {
        LOGGER.info("{}", message);
    }
}
