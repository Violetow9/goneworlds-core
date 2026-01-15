package com.goneworlds.core.daemon.kit.config;

import org.jetbrains.annotations.NotNull;

public record KitArmorConfig(
        @NotNull String slot,
        @NotNull String material
) {
}
