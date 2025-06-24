package com.goneworlds.core.daemon.phase.running.combatlogger;

import com.goneworlds.core.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/29/25
 */

public record CombatLogger(
        @NotNull GamePlayer player,
        @NotNull CombatLoggerData data,
        @NotNull CombatLoggerEntity entity,
        long expirationTime
) {
}
