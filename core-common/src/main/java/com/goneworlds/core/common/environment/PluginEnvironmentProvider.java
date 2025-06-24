package com.goneworlds.core.common.environment;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 10/03/2024
 */

public interface PluginEnvironmentProvider {
    @NotNull CoreEnvironment getEnv() throws IllegalStateException;
}
