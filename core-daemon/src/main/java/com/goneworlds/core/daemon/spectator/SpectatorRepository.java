package com.goneworlds.core.daemon.spectator;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.*;

/**
 * Created by Violetow9 on 10/24/24
 */

@Singleton
public class SpectatorRepository {
    private final Map<UUID, GamePlayer> spectatorToTarget = new HashMap<>();

    public void save(@NotNull UUID playerId, @NotNull GamePlayer targetGamePlayer) {
        this.spectatorToTarget.put(playerId, targetGamePlayer);
    }

    public boolean exists(@NotNull UUID playerId) {
        return this.spectatorToTarget.containsKey(playerId);
    }

    public void remove(@NotNull UUID spectatorUuid) {
        this.spectatorToTarget.remove(spectatorUuid);
    }

    public @NotNull Optional<GamePlayer> getTarget(@NotNull UUID spectatorUuid) {
        return Optional.ofNullable(this.spectatorToTarget.get(spectatorUuid));
    }

    public @NotNull Collection<UUID> getSpectators() {
        return this.spectatorToTarget.keySet();
    }

    public @NotNull Set<Map.Entry<UUID, GamePlayer>> getEntries() {
        return this.spectatorToTarget.entrySet();
    }

    public @NotNull Collection<UUID> getSpectatorsByTarget(@NotNull UUID targetId) {
        List<UUID> spectators = new ArrayList<>();
        for (Map.Entry<UUID, GamePlayer> entry : this.spectatorToTarget.entrySet()) {
            if (entry.getValue().id().equals(targetId)) {
                spectators.add(entry.getKey());
            }
        }
        return spectators;
    }
}
