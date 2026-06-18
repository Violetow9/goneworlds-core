package com.goneworlds.core.daemon.map.lobby;

import com.goneworlds.core.daemon.world.WorldSpawnPoint;
import org.jetbrains.annotations.NotNull;

public record LobbyMap(
        @NotNull String worldName,
        @NotNull WorldSpawnPoint spawnPoint
) {
}
