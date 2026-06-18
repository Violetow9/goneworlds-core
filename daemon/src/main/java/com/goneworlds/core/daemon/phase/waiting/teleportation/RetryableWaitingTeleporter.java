package com.goneworlds.core.daemon.phase.waiting.teleportation;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * Created by Violetow9 on 4/29/25
 */

@RequiredArgsConstructor
public class RetryableWaitingTeleporter implements WaitingTeleporter {
    private final WaitingTeleporter waitingTeleporter;
    private final int maxRetries;

    @Override
    public @NotNull CompletableFuture<Boolean> teleportToLobbySpawn(@NotNull UUID playerId) {
        return CompletableFuture.supplyAsync(() -> {
            for (int i = 0; i < this.maxRetries; i++) {
                try {
                    Boolean result = this.waitingTeleporter.teleportToLobbySpawn(playerId)
                            .get(10, TimeUnit.SECONDS);
                    if (!result) {
                        continue;
                    }
                    return true;
                } catch (InterruptedException | ExecutionException | TimeoutException ignored) {

                }
            }
            return false;
        });
    }
}
