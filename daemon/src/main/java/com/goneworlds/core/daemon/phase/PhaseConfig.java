package com.goneworlds.core.daemon.phase;

import org.jetbrains.annotations.NotNull;

public record PhaseConfig(
        @NotNull Idling idling,
        @NotNull Waiting waiting,
        @NotNull Starting starting,
        @NotNull Running running,
        @NotNull Ending ending
) {

    public record Idling() {
    }

    public record Waiting(
            int requiredPlayersToStart,
            int minPlayerPercentageToStart,
            int maxWaitTimeInSeconds
    ) {
    }

    public record Starting(
            int secondsBeforeStart,
            int requiredPlayersToStart
    ) {
    }

    public record Running(
            int secondsBeforePvP,
            @NotNull Border border,
            @NotNull CombatLogger combatLogger,
            @NotNull Spectator spectator,
            @NotNull Revive revive
    ) {

        public record Border(
                @NotNull String worldName,
                int startingSize,
                int endingSize,
                int secondsBeforeStartShrinking,
                int secondsToFullyShrink
        ) {
        }

        public record CombatLogger(
                int tagDurationInSeconds,
                int tagDurationCheckIntervalInSeconds
        ) {
        }

        public record Spectator(
                int targetDistanceCheckerTickInterval,
                int maxTargetDistance
        ) {
        }

        public record Revive(
                int tickInterval,
                int requiredTicksToRevive,
                @NotNull Entity entity,
                @NotNull Area area
        ) {
            public record Entity(
                    int customModelData,
                    @NotNull String itemMaterial
            ) {
            }

            public record Area(
                    int checkIntervalInMillis,
                    double radius
            ) {
            }
        }
    }

    public record Ending(
            int secondsBeforeTeleportationToLobbyServer
    ) {
    }
}
