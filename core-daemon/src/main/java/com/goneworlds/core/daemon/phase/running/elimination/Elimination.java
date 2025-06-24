package com.goneworlds.core.daemon.phase.running.elimination;

import com.goneworlds.core.daemon.phase.running.dropout.DropOut;
import com.goneworlds.core.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 31/01/2025
 */

public record Elimination(
        @NotNull GamePlayer player,
        @NotNull EliminationReason reason,
        @NotNull DropOut dropOut,
        @NotNull EliminationExecutor eliminationExecutor
) {
}
