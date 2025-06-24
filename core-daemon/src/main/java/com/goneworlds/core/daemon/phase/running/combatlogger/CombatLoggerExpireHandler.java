package com.goneworlds.core.daemon.phase.running.combatlogger;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/19/25
 */

public interface CombatLoggerExpireHandler {
    void handleExpiration(@NotNull CombatLogger combatLogger);
}
