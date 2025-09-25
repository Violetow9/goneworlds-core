package com.goneworlds.core.bukkit.group;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 11/09/2025
 */

public interface GroupRepository {
    boolean isInGroup(@NotNull UUID playerId);

    @NotNull Optional<Group> getByPlayerId(@NotNull UUID playerId);

    void save(@NotNull UUID playerId, @NotNull Group group);

    void delete(@NotNull UUID playerId);
}
