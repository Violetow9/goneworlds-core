package com.goneworlds.core.daemon.phase.running.resource;

import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 22/01/2025
 */

public record ResourceGenerationConfig(
        @NotNull String worldName,
        @NotNull List<ResourcePercentageConfig> percentages,
        @NotNull List<ResourceCityConfig> cityResources,
        @NotNull List<ResourcePosition> globalResources
) {
}
