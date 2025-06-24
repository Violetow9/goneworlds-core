package com.goneworlds.core.daemon.phase.waiting;

/**
 * Created by Violetow9 on 14/01/2025
 */

public record WaitingConfig(
        int requiredPlayersToStart,
        int minPlayerPercentageToStart,
        int maxWaitTimeInSeconds
) {
}
