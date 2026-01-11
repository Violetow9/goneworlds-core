package com.goneworlds.core.daemon.phase;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.atomic.AtomicReference;

/**
 * Created by Violetow9 on 12/01/2025
 */

@Singleton
public class PhaseService {
    private static final Logger LOGGER = LoggerFactory.getLogger(PhaseService.class);

    private final PluginManager pluginManager;

    private final AtomicReference<Phase> currentPhase = new AtomicReference<>();

    @Inject
    public PhaseService(PluginManager pluginManager) {
        this.pluginManager = pluginManager;
    }

    public void changePhase(@NotNull Phase newPhase) {
        Phase oldPhase = this.currentPhase.getAndSet(newPhase);
        if (oldPhase != null) {
            LOGGER.info("Ending phase: {}", oldPhase);
            this.pluginManager.callEvent(new PhaseEndEvent(oldPhase));
        }

        this.currentPhase.set(newPhase);
        LOGGER.info("Starting phase: {}", this.currentPhase);
        this.pluginManager.callEvent(new PhaseStartEvent(newPhase));
        LOGGER.info("Started phase: {}", this.currentPhase);
    }
}
