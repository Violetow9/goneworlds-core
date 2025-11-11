package com.goneworlds.core.daemon.resource;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 22/01/2025
 */

public interface ResourceGenerator {
    @NotNull ResourceGeneration generateResources(@NotNull ResourceGenerationConfig config);
}
