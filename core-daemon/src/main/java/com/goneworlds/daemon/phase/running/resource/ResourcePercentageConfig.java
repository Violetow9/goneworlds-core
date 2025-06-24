package com.goneworlds.daemon.phase.running.resource;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 22/01/2025
 */

public record ResourcePercentageConfig(
        @NotNull ResourceType type,
        double percentage
) {
}
