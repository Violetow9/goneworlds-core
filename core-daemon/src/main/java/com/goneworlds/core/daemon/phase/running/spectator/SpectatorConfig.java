package com.goneworlds.core.daemon.phase.running.spectator;

/**
 * Created by Violetow9 on 1/28/25
 */

public record SpectatorConfig(
        int targetDistanceCheckerTickInterval,
        int maxTargetDistance
) {
}
