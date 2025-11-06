package com.goneworlds.core.agora.lobbyselector;

import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by Violetow9 on 12/5/24
 */

public class InMemoryLobbySelectorRepository implements LobbySelectorRepository {
    private final Map<String, LobbySelectorEntry> lobbies = new ConcurrentHashMap<>();

    @Override
    public @NotNull Collection<LobbySelectorEntry> findAll() {
        return this.lobbies.values();
    }

    @Override
    public @NotNull Optional<LobbySelectorEntry> findById(@NotNull String serverId) {
        return Optional.ofNullable(this.lobbies.get(serverId));
    }

    @Override
    public void save(@NotNull LobbySelectorEntry lobbySelectorEntry) {
        this.lobbies.put(lobbySelectorEntry.getServerId(), lobbySelectorEntry);
    }

    @Override
    public void deleteById(@NotNull String serverId) {
        this.lobbies.remove(serverId);
    }

    @Override
    public void update(@NotNull LobbySelectorEntry lobbySelectorEntry) {
        this.lobbies.replace(lobbySelectorEntry.getServerId(), lobbySelectorEntry);
    }
}
