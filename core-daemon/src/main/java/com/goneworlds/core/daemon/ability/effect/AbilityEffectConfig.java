package com.goneworlds.core.daemon.ability.effect;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public record AbilityEffectConfig(
        @NotNull String type,
        @Nullable String skillName
) {
}
