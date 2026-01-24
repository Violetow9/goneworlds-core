package com.goneworlds.core.daemon.revive.area;

import com.goneworlds.core.daemon.world.WorldBounds;
import com.goneworlds.core.daemon.world.WorldPosition;
import com.goneworlds.core.daemon.world.WorldSpawnPoint;
import org.jetbrains.annotations.NotNull;

public record ReviveArea(
        @NotNull WorldBounds bounds,
        @NotNull WorldSpawnPoint entitySpawnPoint
) {

    public @NotNull WorldPosition getCenter() {
        return this.bounds.getCenter();
    }
}
