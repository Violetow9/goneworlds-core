package com.goneworlds.core.daemon.phase.running.revive;

import com.goneworlds.core.daemon.phase.running.revive.area.ReviveArea;
import com.goneworlds.core.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/6/25
 */

public record ReviveEntry(
        @NotNull ReviveArea area,
        @NotNull GamePlayer initiator,
        @NotNull GamePlayer target,
        @NotNull ReviveProgression progression
) {
}
