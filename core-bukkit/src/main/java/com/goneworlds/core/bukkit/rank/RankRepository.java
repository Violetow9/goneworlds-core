package com.goneworlds.core.bukkit.rank;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 10/01/2026
 */

public interface RankRepository {
    @NotNull Optional<Rank> getPlayerRankById(@NotNull UUID playerId);

    void removePlayerRankById(@NotNull UUID playerId);

    void savePlayerRankById(@NotNull UUID playerId, @NotNull Rank rank);
}
