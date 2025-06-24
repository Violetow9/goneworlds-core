package com.goneworlds.core.common.environment;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Optional;

/**
 * Created by Violetow9 (Paquito) on 16/02/2024
 */

@RequiredArgsConstructor
public enum CoreEnvironment {
    PRODUCTION("prod", false),
    PREPRODUCTION("preprod", false),
    DEVELOPMENT("dev", true),
    TESTING("test", true);

    private final String environment;
    private final boolean isLocal;

    public static @NotNull Optional<CoreEnvironment> fromString(@NotNull String environment) {
        return Arrays.stream(CoreEnvironment.values())
                .filter(env -> env.environment.equalsIgnoreCase(environment))
                .findFirst();
    }

    public boolean isLocal() {
        return this.isLocal;
    }
}
