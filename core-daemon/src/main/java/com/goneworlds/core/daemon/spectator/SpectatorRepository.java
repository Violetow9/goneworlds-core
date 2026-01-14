package com.goneworlds.core.daemon.spectator;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Thread-safe repository for managing spectator-to-target mappings.
 * This repository is accessed from both sync event listeners and async tasks,
 * so all operations must be thread-safe.
 * <p>
 * Created by Violetow9 on 10/24/24
 * Updated: Thread-safety improvements
 */

@Singleton
public class SpectatorRepository {
    private final Map<UUID, GamePlayer> spectatorToTarget = new ConcurrentHashMap<>();

    /**
     * Save or update a spectator-to-target mapping.
     * Thread-safe operation.
     *
     * @param playerId         The spectator's UUID
     * @param targetGamePlayer The target they are spectating
     */
    public void save(@NotNull UUID playerId, @NotNull GamePlayer targetGamePlayer) {
        this.spectatorToTarget.put(playerId, targetGamePlayer);
    }

    /**
     * Check if a player is currently spectating.
     * Thread-safe operation.
     *
     * @param playerId The player's UUID
     * @return true if the player is spectating
     */
    public boolean exists(@NotNull UUID playerId) {
        return this.spectatorToTarget.containsKey(playerId);
    }

    /**
     * Remove a spectator from the repository.
     * Thread-safe operation.
     *
     * @param spectatorUuid The spectator's UUID to remove
     * @return The GamePlayer they were spectating, or null if not found
     */
    public GamePlayer remove(@NotNull UUID spectatorUuid) {
        return this.spectatorToTarget.remove(spectatorUuid);
    }

    /**
     * Get the target a spectator is watching.
     * Thread-safe operation.
     *
     * @param spectatorUuid The spectator's UUID
     * @return Optional containing the target, or empty if not spectating
     */
    public @NotNull Optional<GamePlayer> getTarget(@NotNull UUID spectatorUuid) {
        return Optional.ofNullable(this.spectatorToTarget.get(spectatorUuid));
    }

    /**
     * Get all spectator UUIDs.
     * Returns a snapshot collection that is safe to iterate.
     *
     * @return Collection of all spectator UUIDs
     */
    public @NotNull Collection<UUID> getSpectators() {
        return new HashSet<>(this.spectatorToTarget.keySet());
    }

    /**
     * Get all spectator-to-target entries.
     * Returns a snapshot set that is safe to iterate.
     *
     * @return Set of all entries
     */
    public @NotNull Set<Map.Entry<UUID, GamePlayer>> getEntries() {
        return new HashSet<>(this.spectatorToTarget.entrySet());
    }

    /**
     * Find all spectators watching a specific target.
     * Thread-safe operation that returns a snapshot.
     *
     * @param targetId The target player's UUID
     * @return Collection of spectator UUIDs watching this target
     */
    public @NotNull Collection<UUID> getSpectatorsByTarget(@NotNull UUID targetId) {
        List<UUID> spectators = new ArrayList<>();
        for (Map.Entry<UUID, GamePlayer> entry : this.spectatorToTarget.entrySet()) {
            if (entry.getValue().id().equals(targetId)) {
                spectators.add(entry.getKey());
            }
        }
        return spectators;
    }

    /**
     * Get the total number of active spectators.
     *
     * @return Number of players currently spectating
     */
    public int size() {
        return this.spectatorToTarget.size();
    }

    /**
     * Clear all spectator mappings.
     * Use with caution - typically only needed during shutdown or phase changes.
     */
    public void clear() {
        this.spectatorToTarget.clear();
    }
}