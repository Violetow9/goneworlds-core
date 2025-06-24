package com.goneworlds.core.daemon.phase.running.world;

import com.goneworlds.core.daemon.world.WorldPosition;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 02/12/2024
 */

public record GameWorldConfig(
        @NotNull String worldName,
        @NotNull WorldPosition center,
        @NotNull WorldPosition upperSW,
        @NotNull WorldPosition lowerNE,
        @NotNull List<WorldPosition> spawns
) {
}
