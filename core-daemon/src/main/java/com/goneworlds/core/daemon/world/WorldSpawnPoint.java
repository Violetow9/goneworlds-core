package com.goneworlds.core.daemon.world;

import org.bukkit.Location;
import org.bukkit.World;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 02/09/2024
 */

public record WorldSpawnPoint(@NotNull WorldPosition position, float yaw, float pitch) {

    public @NotNull Location toLocation(@NotNull World world) {
        return new Location(world, position.x(), position.y(), position.z(), yaw, pitch);
    }
}
