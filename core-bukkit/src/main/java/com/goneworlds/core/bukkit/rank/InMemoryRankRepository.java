package com.goneworlds.core.bukkit.rank;

import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by Violetow9 on 10/01/2026
 */

public class InMemoryRankRepository implements RankRepository {
    private final Map<UUID, Rank> playerRanks = new ConcurrentHashMap<>();

    @Override
    public @NotNull Optional<Rank> getPlayerRankById(@NotNull UUID playerId) {
        return Optional.ofNullable(this.playerRanks.get(playerId));
    }

    @Override
    public void removePlayerRankById(@NotNull UUID playerId) {
        this.playerRanks.remove(playerId);
    }

    @Override
    public void savePlayerRankById(@NotNull UUID playerId, @NotNull Rank rank) {
        this.playerRanks.put(playerId, rank);
    }
}
