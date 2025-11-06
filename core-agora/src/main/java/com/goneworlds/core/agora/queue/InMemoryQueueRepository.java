package com.goneworlds.core.agora.queue;

import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Created by Violetow9 on 5/27/25
 */

public class InMemoryQueueRepository implements QueueRepository {
    private final Set<UUID> players = new HashSet<>();

    @Override
    public boolean isInQueue(@NotNull UUID playerId) {
        return this.players.contains(playerId);
    }

    @Override
    public void add(@NotNull UUID playerId) {
        this.players.add(playerId);
    }

    @Override
    public void remove(@NotNull UUID playerId) {
        this.players.remove(playerId);
    }
}
