package com.goneworlds.core.bukkit.scoreboard;

import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 10/01/2025
 */

public class DefaultScoreboardService implements ScoreboardService {
    private final ScoreboardRepository scoreboardRepository;
    private final ScoreboardFactory scoreboardFactory;

    @Inject
    public DefaultScoreboardService(ScoreboardRepository scoreboardRepository,
                                    ScoreboardFactory scoreboardFactory) {
        this.scoreboardRepository = scoreboardRepository;
        this.scoreboardFactory = scoreboardFactory;
    }

    @Override
    public @NotNull Optional<Scoreboard> findScoreboardByPlayerId(@NotNull UUID playerId) {
        return this.scoreboardRepository.find(playerId);
    }

    @Override
    public @NotNull Scoreboard createScoreboard(@NotNull Player player) {
        removeScoreboard(player.getUniqueId());
        Scoreboard scoreboard = this.scoreboardFactory.create(player);
        this.scoreboardRepository.save(player.getUniqueId(), scoreboard);
        return scoreboard;
    }

    @Override
    public void assignScoreboard(@NotNull Player player, @NotNull ScoreboardAdapter scoreboardAdapter) {
        removeScoreboard(player.getUniqueId());
        Scoreboard scoreboard = this.scoreboardFactory.create(player);
        this.scoreboardRepository.save(player.getUniqueId(), scoreboard);
        scoreboardAdapter.onAssign(player, scoreboard);
    }

    @Override
    public void removeScoreboard(@NotNull UUID playerId) {
        Scoreboard scoreboard = this.scoreboardRepository.find(playerId).orElse(null);
        if (scoreboard == null) {
            return;
        }
        scoreboard.delete();
        this.scoreboardRepository.delete(playerId);
    }
}
