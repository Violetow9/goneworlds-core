package com.goneworlds.core.daemon.phase.running.combatlogger;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/19/25
 */

public class RemoveEntityCombatLoggerExpireHandler implements CombatLoggerExpireHandler {
    @Override
    public void handleExpiration(@NotNull CombatLogger combatLogger) {
        combatLogger.entity().remove();
    }
}
