package com.goneworlds.core.common.environment;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 10/03/2024
 */

public class EnvPluginEnvironmentProvider implements PluginEnvironmentProvider {
    private static final String APP_ENV = "APP_ENV";

    @Override
    public @NotNull CoreEnvironment getEnv() throws IllegalStateException {
        return CoreEnvironment.fromString(System.getenv(APP_ENV))
                .orElseThrow(() -> new IllegalStateException("AppEnv not found"));
    }
}
