package com.goneworlds.core.hermes.bukkitserver;

import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 12/06/2024
 */

public class InMemoryBukkitServerRepository implements BukkitServerRepository {
    private final Set<BukkitServer> servers = new HashSet<>();

    @Override
    public @NotNull CompletableFuture<BukkitServer> findById(@NotNull String serverId) {
        return CompletableFuture.completedFuture(this.servers.stream()
                .filter(server -> server.name().equals(serverId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Server not found"))
        );
    }

    @Override
    public @NotNull CompletableFuture<Set<BukkitServer>> findAll() {
        return CompletableFuture.completedFuture(this.servers);
    }
}
