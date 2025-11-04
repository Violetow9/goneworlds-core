package com.goneworlds.core.daemon.phase.running.resource;

import org.bukkit.Location;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 27/01/2025
 */

public class ResourcePositionMapper {

    public @NotNull ResourcePosition fromLocation(@NotNull Location location) {
        return new ResourcePosition(
                location.getBlockX(),
                location.getBlockY(),
                location.getBlockZ()
        );
    }
}
