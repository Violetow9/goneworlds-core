package com.goneworlds.core.daemon.phase.waiting.teleportation;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 4/29/25
 */

public interface WaitingTeleporter {
    @NotNull CompletableFuture<Boolean> teleportToLobbySpawn(@NotNull UUID playerId);
}
