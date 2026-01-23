package com.goneworlds.core.daemon.revive.menu;

import com.goneworlds.core.bukkit.menu.MenuAdapter;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.ReviveEntryRepository;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreaObserver;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamPlayers;
import com.goneworlds.core.daemon.team.TeamService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

@Singleton
public class ReviveMenuAreaObserver implements ReviveAreaObserver {
    private final PlayerAdapter playerAdapter;
    private final MenuService menuService;
    private final TeamService teamService;
    private final ReviveEntryRepository reviveEntryRepository;

    @Inject
    public ReviveMenuAreaObserver(
            PlayerAdapter playerAdapter,
            MenuService menuService,
            TeamService teamService,
            ReviveEntryRepository reviveEntryRepository
    ) {
        this.playerAdapter = playerAdapter;
        this.menuService = menuService;
        this.teamService = teamService;
        this.reviveEntryRepository = reviveEntryRepository;
    }

    @Override
    public void onEnter(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer) {
        Team team = this.teamService.findTeamByPlayerId(gamePlayer.id()).orElseThrow();
        TeamPlayers teammates = team.players().except(gamePlayer.id()).dead().online();

        Player player = this.playerAdapter.fromUuid(gamePlayer.id()).orElseThrow();
        this.menuService.openMenu(player, MenuAdapter.ofAdapter(new ReviveSelectionMenu(
                this.reviveEntryRepository,
                area,
                gamePlayer,
                teammates.toList()
        )));
    }

    @Override
    public void onLeave(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer) {
        Player player = this.playerAdapter.fromUuid(gamePlayer.id()).orElseThrow();
        this.menuService.closeMenu(player);
    }
}
