package com.goneworlds.core.bukkit.scoreboard;

import org.jetbrains.annotations.NotNull;

import java.util.*;

/**
 * Created by Violetow9 on 24/07/2024
 */

public class InMemoryScoreboardRepository implements ScoreboardRepository {
    private final Map<UUID, Scoreboard> scoreboards = new HashMap<>();

    @Override
    public void save(@NotNull UUID playerUuid, @NotNull Scoreboard scoreboard) {
        this.scoreboards.put(playerUuid, scoreboard);
    }

    @Override
    public @NotNull Optional<Scoreboard> find(@NotNull UUID playerUuid) {
        return Optional.ofNullable(this.scoreboards.get(playerUuid));
    }

    @Override
    public @NotNull Collection<Scoreboard> findAll() {
        return this.scoreboards.values();
    }

    @Override
    public void delete(@NotNull UUID playerUuid) {
        this.scoreboards.remove(playerUuid);
    }
}
