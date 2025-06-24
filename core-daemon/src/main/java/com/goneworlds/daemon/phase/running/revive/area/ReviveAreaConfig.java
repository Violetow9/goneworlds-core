package com.goneworlds.daemon.phase.running.revive.area;

import com.goneworlds.daemon.world.WorldPosition;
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
            @NotNull WorldPosition upperBound
    ) {
    }
}
