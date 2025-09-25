package com.goneworlds.core.bukkit.player;

import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by Violetow9 on 7/1/25
 */

public class PlayerPendingService {
    private final Set<UUID> pendingPlayers = ConcurrentHashMap.newKeySet(10);

    public boolean isPending(UUID playerId) {
        return this.pendingPlayers.contains(playerId);
    }

    public void addPending(@NotNull UUID playerId) {
        this.pendingPlayers.add(playerId);
    }

    public void removePending(@NotNull UUID playerId) {
        this.pendingPlayers.remove(playerId);
    }
}
