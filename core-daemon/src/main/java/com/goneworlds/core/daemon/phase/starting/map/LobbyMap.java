package com.goneworlds.core.daemon.phase.starting.map;

import com.goneworlds.core.daemon.world.WorldCuboid;
import org.bukkit.Location;
import org.bukkit.World;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 31/08/2024
 */

public record LobbyMap(
        @NotNull World world,
        int verticalSpawnDetection,
        @NotNull Location spawnLocation,
        @NotNull List<Location> spawns,
        @NotNull WorldCuboid topPlatformArea,
        @NotNull WorldCuboid bottomPlatformArea
) {
}
