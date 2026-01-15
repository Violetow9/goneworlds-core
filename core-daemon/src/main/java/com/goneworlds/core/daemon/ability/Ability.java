package com.goneworlds.core.daemon.ability;

import com.goneworlds.core.daemon.ability.effect.AbilityEffectConfig;
import com.goneworlds.core.daemon.ability.trigger.AbilityTrigger;
import org.jetbrains.annotations.NotNull;

public record Ability(
        @NotNull String id,
        @NotNull String name,
        @NotNull String description,
        @NotNull AbilityTrigger trigger,
        int cooldownTicks,
        @NotNull AbilityEffectConfig effect
) {
}
