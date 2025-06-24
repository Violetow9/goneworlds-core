package com.goneworlds.core.bukkit.scoreboard;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 21/10/2024
 */

public interface ScoreboardService {
    @NotNull Optional<Scoreboard> findScoreboardByPlayerId(@NotNull UUID playerId);

    @NotNull Scoreboard createScoreboard(@NotNull Player player);

    void assignScoreboard(@NotNull Player player, @NotNull ScoreboardAdapter scoreboardAdapter);

    void removeScoreboard(@NotNull UUID playerId);
}
