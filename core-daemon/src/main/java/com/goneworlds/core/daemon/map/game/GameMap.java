package com.goneworlds.core.daemon.map.game;

import com.goneworlds.core.daemon.world.WorldBounds;
import com.goneworlds.core.daemon.world.WorldPosition;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 3/7/25
 */

public record GameMap(
        @NotNull String worldName,
        @NotNull WorldPosition center,
        @NotNull WorldBounds bounds,
        @NotNull List<WorldPosition> spawnPoints,
        @NotNull List<GameMapCity> cities
) {
}
