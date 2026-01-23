package com.goneworlds.core.daemon.phase.running;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.player.GamePlayerPrepareService;
import com.goneworlds.core.daemon.player.GamePlayerPrepareStrategy;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.goneworlds.core.daemon.team.TeamSpawnRepository;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 5/27/25
 */

@Singleton
public class PreparePlayerRunningPhaseObserver implements PhaseObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(PreparePlayerRunningPhaseObserver.class);

    private final PlayerAdapter playerAdapter;
    private final GamePlayerPrepareService gamePlayerPrepareService;
    private final GamePlayerPrepareStrategy gamePlayerPrepareStrategy;
    private final TeamService teamService;
    private final TeamSpawnRepository teamSpawnRepository;

    @Inject
    public PreparePlayerRunningPhaseObserver(
            PlayerAdapter playerAdapter,
            GamePlayerPrepareService gamePlayerPrepareService,
            @RunningBinding GamePlayerPrepareStrategy gamePlayerPrepareStrategy,
            TeamService teamService,
            TeamSpawnRepository teamSpawnRepository
    ) {
        this.playerAdapter = playerAdapter;
        this.gamePlayerPrepareService = gamePlayerPrepareService;
        this.gamePlayerPrepareStrategy = gamePlayerPrepareStrategy;
        this.teamService = teamService;
        this.teamSpawnRepository = teamSpawnRepository;
    }

    @Override
    public void onStart() {
        for (Team team : this.teamService.getTeams().alive()) {
            Location spawnLocation = this.teamSpawnRepository.spawn(team.id()).orElse(null);
            if (spawnLocation == null) {
                LOGGER.warn("Spawn location not found for team {}", team);
                continue;
            }

            for (GamePlayer gamePlayer : team.players().online()) {
                Player player = this.playerAdapter.fromUuid(gamePlayer.id()).orElseThrow();
                player.teleportAsync(spawnLocation);
                this.gamePlayerPrepareService.preparePlayer(gamePlayer, this.gamePlayerPrepareStrategy);
            }
        }
    }

    @Override
    public void onEnd() {

    }
}
