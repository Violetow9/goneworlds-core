package com.goneworlds.daemon.phase.starting;

/**
 * Created by Violetow9 on 1/23/25
 */

public record StartingConfig(
        int secondsBeforeStart,
        int requiredPlayersToStart
) {
}
