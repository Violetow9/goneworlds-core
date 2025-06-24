package com.goneworlds.core.daemon.phase.running.eliminated;

import com.goneworlds.core.daemon.phase.running.elimination.EliminationReason;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 03/01/2025
 */

public record Eliminated(
        @NotNull UUID playerId,
        long time,
        @NotNull EliminationReason reason
) {
}
