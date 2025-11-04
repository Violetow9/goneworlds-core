package com.goneworlds.core.bukkit.player;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 11/4/25
 */

public interface PlayerProfileRepository {
    @NotNull Optional<PlayerProfile> getById(@NotNull UUID playerId);

    void save(@NotNull PlayerProfile profile);

    void delete(@NotNull UUID playerId);
}
