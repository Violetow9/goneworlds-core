package com.goneworlds.core.daemon.revive.menu;

import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuAdapter;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.player.GamePlayerService;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.goneworlds.core.daemon.revive.ReviveEntryRepository;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.progression.ReviveProgression;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamPlayers;
import com.goneworlds.core.daemon.team.TeamService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@Singleton
public class ReviveMenuService {
    private final ReviveMenuEntryRepository reviveMenuEntryRepository;
    private final ReviveEntryRepository reviveEntryRepository;
    private final MenuService menuService;
    private final PlayerAdapter playerAdapter;
    private final TeamService teamService;
    private final GamePlayerService gamePlayerService;

    @Inject
    public ReviveMenuService(
            ReviveMenuEntryRepository reviveMenuEntryRepository,
            ReviveEntryRepository reviveEntryRepository,
            MenuService menuService,
            PlayerAdapter playerAdapter,
            TeamService teamService,
            GamePlayerService gamePlayerService
    ) {
        this.reviveMenuEntryRepository = reviveMenuEntryRepository;
        this.reviveEntryRepository = reviveEntryRepository;
        this.menuService = menuService;
        this.playerAdapter = playerAdapter;
        this.teamService = teamService;
        this.gamePlayerService = gamePlayerService;
    }

    public void openMenu(@NotNull Player player, @NotNull ReviveArea area) {
        GamePlayer initiator = this.gamePlayerService.getById(player.getUniqueId()).orElseThrow();
        Team team = this.teamService.findTeamByPlayerId(initiator.id()).orElseThrow();
        TeamPlayers deadTeammates = team.players().except(initiator.id()).dead().online();

        ReviveSelectionMenu selectionMenu = new ReviveSelectionMenu(
                this,
                area,
                initiator,
                deadTeammates.toList()
        );

        Menu menu = this.menuService.openMenu(player, MenuAdapter.ofAdapter(selectionMenu));

        ReviveMenuEntry entry = new ReviveMenuEntry(initiator, area, menu);
        this.reviveMenuEntryRepository.addEntry(entry);

        // Track teammate slots after entry is created
        int slot = 0;
        for (GamePlayer teammate : deadTeammates) {
            entry.addTeammateSlot(teammate.id(), slot);
            slot++;
        }
    }

    public void closeMenu(@NotNull Player player) {
        this.reviveMenuEntryRepository.remove(player.getUniqueId());
        this.menuService.closeMenu(player);
    }

    public void selectTeammate(@NotNull ReviveArea area, @NotNull GamePlayer initiator, @NotNull GamePlayer teammate) {
        ReviveEntry reviveEntry = new ReviveEntry(
                area,
                initiator,
                teammate,
                new ReviveProgression()
        );
        this.reviveEntryRepository.save(initiator.id(), reviveEntry);

        Player player = this.playerAdapter.fromUuid(initiator.id()).orElse(null);
        if (player != null) {
            closeMenu(player);
        }
    }

    public void selectTeammate(@NotNull ReviveMenuEntry menuEntry, @NotNull GamePlayer teammate) {
        selectTeammate(menuEntry.area(), menuEntry.initiator(), teammate);
    }

    public void addTeammateToOpenMenus(@NotNull GamePlayer deadTeammate, @NotNull Team team) {
        for (ReviveMenuEntry entry : this.reviveMenuEntryRepository.getAllEntries()) {
            if (!team.players().contains(entry.initiator().id())) {
                continue;
            }

            if (entry.initiator().id().equals(deadTeammate.id())) {
                continue;
            }

            int slot = entry.getNextAvailableSlot();
            MenuButton button = MenuButton.ofAdapter(new ReviveMenuTeammateButton(
                    this,
                    entry.area(),
                    entry.initiator(),
                    deadTeammate
            ));
            entry.menu().set(slot, button);
            entry.addTeammateSlot(deadTeammate.id(), slot);
        }
    }

    public void removeTeammateFromOpenMenus(@NotNull UUID teammateId, @NotNull Team team) {
        for (ReviveMenuEntry entry : this.reviveMenuEntryRepository.getAllEntries()) {
            if (!team.players().contains(entry.initiator().id())) {
                continue;
            }

            entry.getTeammateSlot(teammateId).ifPresent(slot -> {
                entry.menu().remove(slot);
                entry.removeTeammateSlot(teammateId);
            });
        }
    }
}
