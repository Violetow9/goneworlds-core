package com.goneworlds.core.daemon.revive.menu;

import com.goneworlds.core.bukkit.menu.MenuService;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.elimination.Elimination;
import com.goneworlds.core.daemon.elimination.EliminationObserver;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.team.Team;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ReviveMenuEliminationObserver implements EliminationObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReviveMenuEliminationObserver.class);

    private final PlayerAdapter playerAdapter;
    private final MenuService menuService;
    private final ReviveMenuEntryRepository reviveMenuEntryRepository;
    private final ReviveMenuService reviveMenuService;

    @Inject
    public ReviveMenuEliminationObserver(
            PlayerAdapter playerAdapter,
            MenuService menuService,
            ReviveMenuEntryRepository reviveMenuEntryRepository,
            ReviveMenuService reviveMenuService
    ) {
        this.playerAdapter = playerAdapter;
        this.menuService = menuService;
        this.reviveMenuEntryRepository = reviveMenuEntryRepository;
        this.reviveMenuService = reviveMenuService;
    }

    @Override
    public void onElimination(@NotNull Elimination elimination) {
        GamePlayer eliminated = elimination.player();
        Team team = elimination.team();

        // Clear menu if eliminated player had one open
        ReviveMenuEntry menuEntry = this.reviveMenuEntryRepository.getEntry(eliminated.id()).orElse(null);
        if (menuEntry != null) {
            LOGGER.info("Closing revive menu for eliminated player {}", eliminated.id());
            this.reviveMenuEntryRepository.remove(eliminated.id());
            Player player = this.playerAdapter.fromUuid(eliminated.id()).orElse(null);
            if (player != null) {
                LOGGER.info("Closing revive menu for eliminated player {} (Bukkit Player found)", eliminated.id());
                this.menuService.closeMenu(player);
            }
        }

        // Add eliminated player to teammates' open menus
        this.reviveMenuService.addTeammateToOpenMenus(eliminated, team);
    }
}
