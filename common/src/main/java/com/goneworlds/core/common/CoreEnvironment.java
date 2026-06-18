package com.goneworlds.core.common;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public enum CoreEnvironment {
    DEV,
    PROD;

    public static final String ENVIRONMENT_VARIABLE = "PLUGIN_ENVIRONMENT";

    public static @NotNull Optional<CoreEnvironment> fromString(@NotNull String value) {
        try {
            return Optional.of(CoreEnvironment.valueOf(value.toUpperCase()));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    public boolean isDev() {
        return this == DEV;
    }

    public boolean isProd() {
        return this == PROD;
    }
}
