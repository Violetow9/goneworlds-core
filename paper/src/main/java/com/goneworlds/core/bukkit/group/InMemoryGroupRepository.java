package com.goneworlds.core.bukkit.group;

import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 11/09/2025
 */

public class InMemoryGroupRepository implements GroupRepository {
    private final Map<UUID, Group> groups = new HashMap<>();

    @Override
    public boolean isInGroup(@NotNull UUID playerId) {
        return this.groups.containsKey(playerId);
    }

    @Override
    public @NotNull Optional<Group> getByPlayerId(@NotNull UUID playerId) {
        return Optional.ofNullable(this.groups.get(playerId));
    }

    @Override
    public void save(@NotNull UUID playerId, @NotNull Group group) {
        this.groups.put(playerId, group);
    }

    @Override
    public void delete(@NotNull UUID groupId) {
        this.groups.remove(groupId);
    }
}
