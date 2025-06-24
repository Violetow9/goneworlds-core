package com.goneworlds.core.daemon.phase.running.combatlogger;

import com.goneworlds.core.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/19/25
 */

public interface CombatLoggerDeathHandler {
    void handleEnvironmentDeath(@NotNull CombatLogger combatLogger);

    void handleKilledByPlayerDeath(@NotNull CombatLogger combatLogger, @NotNull GamePlayer killer);
}
