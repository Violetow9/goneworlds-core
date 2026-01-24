package com.goneworlds.core.daemon.revive.area;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.util.BoundingBox;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/5/25
 */

public record ReviveArea(
        @NotNull World world,
        @NotNull BoundingBox boundingBox,
        @NotNull Location entitySpawnLocation
) {

    public @NotNull Location getCenter() {
        return this.boundingBox.getCenter().toLocation(this.world);
    }
}
