package com.goneworlds.core.common.environment;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 10/03/2024
 */

@RequiredArgsConstructor
public class SpecificPluginEnvironmentProvider implements PluginEnvironmentProvider {
    private final CoreEnvironment appEnv;

    @Override
    public @NotNull CoreEnvironment getEnv() throws IllegalStateException {
        return this.appEnv;
    }
}
