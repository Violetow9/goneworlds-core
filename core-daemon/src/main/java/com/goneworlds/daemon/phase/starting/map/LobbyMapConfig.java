package com.goneworlds.daemon.phase.starting.map;

import com.goneworlds.daemon.world.WorldPosition;
import com.goneworlds.daemon.world.WorldSpawnPoint;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 02/12/2024
 */

public record LobbyMapConfig(
        @NotNull String worldName,
        int size,
        int verticalSpawnDetection,
        @NotNull WorldSpawnPoint spawnPoint,
        @NotNull List<WorldSpawnPoint> spawnPoints,
        @NotNull WorldPosition topSpawnUpperSW,
        @NotNull WorldPosition topSpawnLowerNE,
        @NotNull WorldPosition bottomSpawnUpperSW,
        @NotNull WorldPosition bottomSpawnLowerNE
) {
}
