package com.goneworlds.core.daemon.revive;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Repository to track recently revived players for fall damage protection.
 * Created by Violetow9
 */

@Singleton
public class RevivedPlayerRepository {
    private final Set<UUID> revivedPlayers = ConcurrentHashMap.newKeySet();

    public void add(@NotNull UUID playerId) {
        this.revivedPlayers.add(playerId);
    }

    public void remove(@NotNull UUID playerId) {
        this.revivedPlayers.remove(playerId);
    }

    public boolean contains(@NotNull UUID playerId) {
        return this.revivedPlayers.contains(playerId);
    }
}
