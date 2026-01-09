package com.goneworlds.core.daemon.combatlogger;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/19/25
 */

@Singleton
public class RemoveEntityCombatLoggerExpireHandler implements CombatLoggerExpireHandler {
    @Override
    public void handleExpiration(@NotNull CombatLogger combatLogger) {
        combatLogger.entity().remove();
    }
}
