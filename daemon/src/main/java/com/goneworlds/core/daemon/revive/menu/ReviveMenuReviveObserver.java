package com.goneworlds.core.daemon.revive.menu;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.ReviveObserver;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

@Singleton
public class ReviveMenuReviveObserver implements ReviveObserver {
    private final ReviveMenuService reviveMenuService;
    private final TeamService teamService;

    @Inject
    public ReviveMenuReviveObserver(
            ReviveMenuService reviveMenuService,
            TeamService teamService
    ) {
        this.reviveMenuService = reviveMenuService;
        this.teamService = teamService;
    }

    @Override
    public void onRevive(@NotNull GamePlayer gamePlayer) {
        Team team = this.teamService.findTeamByPlayerId(gamePlayer.id()).orElse(null);
        if (team == null) {
            return;
        }

        this.reviveMenuService.removeTeammateFromOpenMenus(gamePlayer.id(), team);
    }
}
