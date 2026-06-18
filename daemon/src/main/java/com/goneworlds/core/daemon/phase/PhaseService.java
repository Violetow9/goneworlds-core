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
    private final PhaseTransitionValidator validator;

    private final AtomicReference<Phase> currentPhase = new AtomicReference<>();

    @Inject
    public PhaseService(PluginManager pluginManager, PhaseTransitionValidator validator) {
        this.pluginManager = pluginManager;
        this.validator = validator;
    }

    public void changePhase(@NotNull Phase newPhase) {
        Phase oldPhase = this.currentPhase.get();

        try {
            this.validator.validateTransition(oldPhase, newPhase);
        } catch (IllegalArgumentException e) {
            LOGGER.error("Invalid phase transition attempted: {} -> {}", oldPhase, newPhase);
            throw e;
        }

        if (oldPhase != null) {
            LOGGER.info("Ending phase: {}", oldPhase);
            try {
                this.pluginManager.callEvent(new PhaseEndEvent(oldPhase));
                LOGGER.info("Ended phase: {}", oldPhase);
            } catch (Exception e) {
                LOGGER.error("Error ending phase {}", oldPhase, e);
                return;
            }
        }

        Phase previous = currentPhase.getAndSet(newPhase);
        LOGGER.info("Phase transition: {} -> {}", previous, newPhase);

        LOGGER.info("Starting phase: {}", newPhase);
        try {
            this.pluginManager.callEvent(new PhaseStartEvent(newPhase));
            LOGGER.info("Started phase: {}", newPhase);
        } catch (Exception e) {
            LOGGER.error("Error starting phase {}", newPhase, e);
            throw new PhaseTransitionException(
                    "Failed to start phase " + newPhase + " - system may be in inconsistent state",
                    e
            );
        }
    }
}
