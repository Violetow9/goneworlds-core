package com.goneworlds.core.agora.hero.selection.leave;

import com.goneworlds.core.agora.player.LobbyPlayerJoinHotbarAdapter;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 28/06/2025
 */

public class PlayerHeroSelectionLeaveListener implements Listener {
    private final MenuService menuService;
    private final HotbarService hotbarService;
    private final LobbyPlayerJoinHotbarAdapter lobbyPlayerJoinHotbarAdapter;

    @Inject
    public PlayerHeroSelectionLeaveListener(
            MenuService menuService,
            HotbarService hotbarService,
            LobbyPlayerJoinHotbarAdapter lobbyPlayerJoinHotbarAdapter
    ) {
        this.menuService = menuService;
        this.hotbarService = hotbarService;
        this.lobbyPlayerJoinHotbarAdapter = lobbyPlayerJoinHotbarAdapter;
    }

    @EventHandler
    public void onLeave(HeroSelectionLeaveEvent event) {
        Player player = event.getPlayer();
        this.menuService.closeMenu(player);
        this.hotbarService.openHotbar(player, this.lobbyPlayerJoinHotbarAdapter);
    }
}
