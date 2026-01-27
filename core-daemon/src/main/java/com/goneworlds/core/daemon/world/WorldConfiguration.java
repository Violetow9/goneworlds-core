package com.goneworlds.core.daemon.world;

import org.jetbrains.annotations.NotNull;

public record WorldConfiguration(
        @NotNull WorldType type
) {
}
