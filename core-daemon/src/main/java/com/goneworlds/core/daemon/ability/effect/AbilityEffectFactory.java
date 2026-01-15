package com.goneworlds.core.daemon.ability.effect;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class AbilityEffectFactory {
    private static final Logger LOGGER = LoggerFactory.getLogger(AbilityEffectFactory.class);

    public @NotNull AbilityEffect create(@NotNull AbilityEffectConfig config) {
        return switch (config.type()) {
            case "mythicmobs_skill" -> {
                if (config.skillName() == null) {
                    throw new IllegalArgumentException("MythicMobs skill effect requires skillName");
                }
                yield new MythicMobsAbilityEffect(config.skillName());
            }
            default -> {
                LOGGER.warn("Unknown ability effect type: {}", config.type());
                yield context -> LOGGER.warn("No-op effect executed for type: {}", config.type());
            }
        };
    }
}
