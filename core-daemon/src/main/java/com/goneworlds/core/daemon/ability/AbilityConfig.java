package com.goneworlds.core.daemon.ability;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public record AbilityConfig(
        @NotNull List<Ability> abilities
) {
}
