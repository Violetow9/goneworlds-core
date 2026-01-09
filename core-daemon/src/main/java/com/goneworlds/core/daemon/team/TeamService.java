package com.goneworlds.core.daemon.team;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 06/09/2024
 */

@Singleton
public class TeamService {
    private final TeamRepository teamRepository;

    @Inject
    public TeamService(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    public @NotNull Teams getTeams() {
        return new Teams(new HashSet<>(this.teamRepository.findAll()));
    }

    public @NotNull Optional<Team> findTeamByPlayerId(@NotNull UUID playerId) {
        return this.teamRepository.findAll().stream()
                .filter(team -> team.players().player(playerId).isPresent())
                .findFirst();
    }
}
