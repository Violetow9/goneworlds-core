package com.goneworlds.core.daemon.elimination;

import com.goneworlds.core.daemon.dropout.DropOut;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.team.Team;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 31/01/2025
 */

public record Elimination(
        @NotNull GamePlayer player,
        @NotNull Team team,
        @NotNull EliminationReason reason,
        @NotNull DropOut dropOut,
        @NotNull EliminationExecutor eliminationExecutor
) {
}
