package com.goneworlds.core.daemon.revive.area;

import com.goneworlds.core.daemon.world.WorldPosition;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 12/02/2025
 */

public record ReviveAreaConfig(
        int checkIntervalInMillis,
        @NotNull List<AreaConfig> areas
) {
    public record AreaConfig(
            @NotNull WorldPosition lowerBound,
            @NotNull WorldPosition upperBound,
            @NotNull WorldPosition entitySpawnPoint,
            float entityYaw
    ) {
    }
}
