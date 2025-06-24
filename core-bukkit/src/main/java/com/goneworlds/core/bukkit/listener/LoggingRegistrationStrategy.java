package com.goneworlds.core.bukkit.listener;

import com.google.inject.Inject;
import org.bukkit.event.Listener;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 23/06/2024
 */

public class LoggingRegistrationStrategy implements ListenerRegistrationStrategy {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingRegistrationStrategy.class);

    private final ListenerRegistrationStrategy delegate;

    @Inject
    public LoggingRegistrationStrategy(ListenerRegistrationStrategy delegate) {
        this.delegate = delegate;
    }

    @Override
    public void register(@NotNull Listener listener) {
        LOGGER.info("Registering listener: {}", listener);
        this.delegate.register(listener);
    }

    @Override
    public void unregister(@NotNull Listener listener) {
        LOGGER.info("Unregistering listener: {}", listener);
        this.delegate.unregister(listener);
    }
}
