package com.goneworlds.core.daemon.revive.display;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by Violetow9 on 17/02/2025
 */

@Singleton
public class ReviveDisplayRepository {
    private final Map<UUID, ReviveDisplayEntry> reviveDisplayEntries = new ConcurrentHashMap<>();

    public @NotNull Optional<ReviveDisplayEntry> findByPlayerId(@NotNull UUID playerId) {
        return Optional.ofNullable(this.reviveDisplayEntries.get(playerId));
    }

    public void save(@NotNull UUID playerId, @NotNull ReviveDisplayEntry reviveDisplayEntry) {
        this.reviveDisplayEntries.put(playerId, reviveDisplayEntry);
    }

    public void remove(@NotNull UUID playerId) {
        this.reviveDisplayEntries.remove(playerId);
    }

    public @NotNull Map<UUID, ReviveDisplayEntry> getAll() {
        return this.reviveDisplayEntries;
    }
}
