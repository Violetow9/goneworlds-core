package com.goneworlds.core.daemon.ability;

import com.goneworlds.core.daemon.ability.effect.AbilityEffect;
import com.goneworlds.core.daemon.kit.KitItemAction;
import org.jetbrains.annotations.NotNull;

public record Ability(
        @NotNull String id,
        @NotNull String name,
        @NotNull String description,
        int cooldownTicks,
        @NotNull AbilityType type,
        @NotNull KitItemAction triggerAction,
        @NotNull AbilityEffect effect
) {
}
