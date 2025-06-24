package com.goneworlds.core.daemon.phase.running.border;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 02/12/2024
 */

public record BorderConfig(
        @NotNull String worldName,
        int startingSize,
        int endingSize,
        int secondsBeforeStartShrinking,
        int secondsToFullyShrink
) {
}
