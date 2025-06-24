package com.goneworlds.core.daemon.phase.running.revive;

import com.goneworlds.core.daemon.phase.running.revive.area.ReviveAreaConfig;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 2/5/25
 */

public record ReviveConfig(
        @NotNull List<ReviveAreaConfig> areas,
        int tickInterval,
        int requiredTicksToRevive
) {
}
