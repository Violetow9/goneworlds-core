package com.goneworlds.core.hermes.bukkitserver;

import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 12/06/2024
 */

public interface BukkitServerRepository {
    @NotNull CompletableFuture<BukkitServer> findById(@NotNull String serverId);

    @NotNull CompletableFuture<Set<BukkitServer>> findAll();
}
