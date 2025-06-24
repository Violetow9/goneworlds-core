package com.goneworlds.core.daemon.phase;

import com.google.inject.Inject;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 12/01/2025
 */

public class PhaseService {
    private static final Logger LOGGER = LoggerFactory.getLogger(PhaseService.class);

    private final PluginManager pluginManager;

    private Phase currentPhase;

    @Inject
    public PhaseService(PluginManager pluginManager) {
        this.pluginManager = pluginManager;
    }

    public void changePhase(@NotNull Phase newPhase) {
        if (this.currentPhase != null) {
            LOGGER.info("Ending phase: {}", this.currentPhase);
            this.pluginManager.callEvent(new PhaseEndEvent(this.currentPhase));
            LOGGER.info("Ended phase: {}", this.currentPhase);
        }

        this.currentPhase = newPhase;
        LOGGER.info("Starting phase: {}", this.currentPhase);
        this.pluginManager.callEvent(new PhaseStartEvent(this.currentPhase));
        LOGGER.info("Started phase: {}", this.currentPhase);
    }
}
