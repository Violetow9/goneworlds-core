package com.goneworlds.core.daemon.player;

import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 5/27/25
 */

@Singleton
public class GamePlayerService {
    private final TeamService teamService;

    @Inject
    public GamePlayerService(TeamService teamService) {
        this.teamService = teamService;
    }

    public @NotNull Optional<GamePlayer> getById(@NotNull UUID playerId) {
        for (Team team : this.teamService.getTeams()) {
            for (GamePlayer player : team.players()) {
                if (player.id().equals(playerId)) {
                    return Optional.of(player);
                }
            }
        }
        return Optional.empty();
    }
}
