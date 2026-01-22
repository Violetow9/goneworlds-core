package com.goneworlds.core.daemon.revive.display;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.ReviveObserver;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ReviveDisplayReviveObserver implements ReviveObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReviveDisplayReviveObserver.class);

    private final TeamService teamService;
    private final ReviveDisplayRepository reviveDisplayRepository;
    private final ReviveDisplayService reviveDisplayService;

    @Inject
    public ReviveDisplayReviveObserver(
            TeamService teamService,
            ReviveDisplayRepository reviveDisplayRepository,
            ReviveDisplayService reviveDisplayService
    ) {
        this.teamService = teamService;
        this.reviveDisplayRepository = reviveDisplayRepository;
        this.reviveDisplayService = reviveDisplayService;
    }

    @Override
    public void onRevive(@NotNull GamePlayer gamePlayer) {
        // 1. Find teammates with revive displays for this player, if any exist remove revived player's display from them
        Team team = this.teamService.findTeamByPlayerId(gamePlayer.id()).orElseThrow(() -> {
            LOGGER.error("No team found for player {} on revive", gamePlayer.id());
            return new IllegalStateException("No team found for player " + gamePlayer.id());
        });

        for (GamePlayer teammate : team.players().except(gamePlayer.id()).online().alive()) {
            ReviveDisplayEntry entry = this.reviveDisplayRepository.findByPlayerId(teammate.id()).orElse(null);
            if (entry == null) {
                continue;
            }

            this.reviveDisplayService.removeTeammateDisplay(entry, gamePlayer.id());
        }
    }
}
