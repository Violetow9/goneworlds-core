package com.goneworlds.core.daemon.resource;

import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 22/01/2025
 */

public record ResourceCityConfig(
        @NotNull String name,
        @NotNull List<ResourcePosition> positions
) {
}
