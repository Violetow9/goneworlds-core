package com.goneworlds.core.daemon.revive;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by Violetow9 on 2/5/25
 */

@Singleton
public class ReviveEntryRepository {
    private final Map<UUID, ReviveEntry> entryMap = new ConcurrentHashMap<>();

    public @NotNull Optional<ReviveEntry> getByPlayerId(@NotNull UUID playerId) {
        return Optional.ofNullable(this.entryMap.get(playerId));
    }

    public boolean existsByPlayerId(@NotNull UUID playerId) {
        return this.entryMap.containsKey(playerId);
    }

    public void save(@NotNull UUID playerId, @NotNull ReviveEntry reviveEntry) {
        this.entryMap.put(playerId, reviveEntry);
    }

    public void remove(@NotNull UUID playerId) {
        this.entryMap.remove(playerId);
    }

    public @NotNull Collection<ReviveEntry> getAll() {
        return this.entryMap.values();
    }
}
