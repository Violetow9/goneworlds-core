package com.goneworlds.core.daemon.win;

import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.goneworlds.core.daemon.team.Teams;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.plugin.PluginManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 05/09/2024
 */

@Singleton
public class WinService {
    private static final Logger LOGGER = LoggerFactory.getLogger(WinService.class);

    private final PluginManager pluginManager;
    private final TeamService teamService;

    @Inject
    public WinService(
            PluginManager pluginManager,
            TeamService teamService
    ) {
        this.pluginManager = pluginManager;
        this.teamService = teamService;
    }

    public void checkWin() {
        LOGGER.info("Checking for win");
        Teams teams = this.teamService.getTeams().alive();

        if (teams.count() >= 2) {
            for (Team team : teams) {
                LOGGER.info("Team {} is still alive", team.id());
            }
            return;
        }

        if (teams.count() != 1) {
            LOGGER.error("No alive team left");
            return;
        }

        Team winningTeam = teams.toList().getFirst();
        if (winningTeam == null) {
            LOGGER.error("Winning team is null");
            return;
        }

        this.pluginManager.callEvent(new WinEvent(winningTeam));
    }
}
