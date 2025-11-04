package com.goneworlds.core.bukkit.player;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 11/4/25
 */

public class AstraeusPlayerProfileFetcher implements PlayerProfileFetcher {

    @Override
    public @NotNull CompletableFuture<PlayerProfile> fetchById(@NotNull UUID playerId) {
        return null;
    }
}
