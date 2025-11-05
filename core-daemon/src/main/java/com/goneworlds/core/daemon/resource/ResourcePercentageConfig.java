package com.goneworlds.core.daemon.resource;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 22/01/2025
 */

public record ResourcePercentageConfig(
        @NotNull ResourceType type,
        double percentage
) {
}
