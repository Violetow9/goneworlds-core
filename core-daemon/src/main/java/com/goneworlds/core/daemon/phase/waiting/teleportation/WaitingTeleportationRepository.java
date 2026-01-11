package com.goneworlds.core.daemon.phase.waiting.teleportation;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 4/29/25
 */

@Singleton
public class WaitingTeleportationRepository {
    private final Map<UUID, WaitingTeleportation> teleportationMap = new HashMap<>();

    public void add(@NotNull UUID playerId, @NotNull WaitingTeleportation teleportation) {
        this.teleportationMap.put(playerId, teleportation);
    }

    public void remove(@NotNull UUID playerId) {
        this.teleportationMap.remove(playerId);
    }

    public @NotNull Optional<WaitingTeleportation> get(@NotNull UUID playerId) {
        return Optional.ofNullable(this.teleportationMap.get(playerId));
    }

}
