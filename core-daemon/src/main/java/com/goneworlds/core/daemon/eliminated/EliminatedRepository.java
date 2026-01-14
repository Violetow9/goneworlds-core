package com.goneworlds.core.daemon.eliminated;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by Violetow9 on 03/01/2025
 */

@Singleton
public class EliminatedRepository {
    private final Map<UUID, Eliminated> eliminatedMap = new ConcurrentHashMap<>();

    public void add(@NotNull Eliminated eliminated) {
        this.eliminatedMap.put(eliminated.playerId(), eliminated);
    }

    public void remove(@NotNull UUID playerId) {
        this.eliminatedMap.remove(playerId);
    }

    public boolean contains(@NotNull UUID playerId) {
        return this.eliminatedMap.containsKey(playerId);
    }

    public @NotNull Optional<Eliminated> get(@NotNull UUID playerId) {
        return Optional.ofNullable(this.eliminatedMap.get(playerId));
    }
}
