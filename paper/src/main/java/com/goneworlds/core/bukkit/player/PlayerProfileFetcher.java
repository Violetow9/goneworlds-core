package com.goneworlds.core.bukkit.player;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 11/4/25
 */

public interface PlayerProfileFetcher {
    @NotNull CompletableFuture<PlayerProfile> fetchById(@NotNull UUID playerId);
}
