package com.goneworlds.core.daemon.combatlogger;

/**
 * Created by Violetow9 on 1/29/25
 */

public record CombatLoggerConfig(
        long tagDurationInSeconds,
        int tagDurationCheckIntervalInSeconds
) {
}
