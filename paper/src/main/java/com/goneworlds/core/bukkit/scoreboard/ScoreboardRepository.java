package com.goneworlds.core.bukkit.scoreboard;

import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 24/07/2024
 */

public interface ScoreboardRepository {
    void save(@NotNull UUID playerUuid, @NotNull Scoreboard scoreboard);

    @NotNull
    Optional<Scoreboard> find(@NotNull UUID playerUuid);

    @NotNull Collection<Scoreboard> findAll();

    void delete(@NotNull UUID playerUuid);
}
