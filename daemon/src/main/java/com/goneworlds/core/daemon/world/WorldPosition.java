package com.goneworlds.core.daemon.world;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 02/09/2024
 */

public record WorldPosition(
        int x,
        int y,
        int z
) {

    public static @NotNull WorldPosition fromLocation(@NotNull Location location) {
        return new WorldPosition((int) location.getX(), (int) location.getY(), (int) location.getZ());
    }

    public @NotNull Location toLocation(@NotNull World world) {
        return new Location(world, this.x, this.y, this.z);
    }

    public @NotNull Vector toVector() {
        return new Vector(this.x, this.y, this.z);
    }
}
