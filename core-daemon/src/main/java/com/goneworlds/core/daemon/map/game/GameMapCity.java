package com.goneworlds.core.daemon.map.game;

import com.goneworlds.core.daemon.world.WorldPosition;
import org.jetbrains.annotations.NotNull;

public record GameMapCity(
        @NotNull String name,
        @NotNull WorldPosition center,
        double radius
) {
}
