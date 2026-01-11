package com.goneworlds.core.daemon.phase.waiting.teleportation;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 4/29/25
 */

@Singleton
public class WaitingTeleportationService {
    private final WaitingTeleportationRepository waitingTeleportationRepository;
    private final WaitingTeleporter waitingTeleporter;

    @Inject
    public WaitingTeleportationService(
            WaitingTeleportationRepository waitingTeleportationRepository,
            WaitingTeleporter waitingTeleporter
    ) {
        this.waitingTeleportationRepository = waitingTeleportationRepository;
        this.waitingTeleporter = waitingTeleporter;
    }

    public void teleportToSpawn(@NotNull UUID playerId) {
        if (this.waitingTeleportationRepository.get(playerId).isPresent()) {
            throw new IllegalStateException("Player is already teleporting");
        }

        WaitingTeleportation waitingTeleportation = new CompletableWaitingTeleportation(
                this.waitingTeleporter.teleportToLobbySpawn(playerId)
        );
        this.waitingTeleportationRepository.add(
                playerId,
                waitingTeleportation
        );
    }
}
