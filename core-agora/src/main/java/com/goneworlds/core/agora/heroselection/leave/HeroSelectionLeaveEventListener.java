package com.goneworlds.core.agora.heroselection.leave;

import com.goneworlds.core.agora.player.LobbyPlayerBinding;
import com.goneworlds.core.bukkit.api.menu.MenuService;
import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionLeaveEventListener implements Listener {
    private final MenuService menuService;
    private final HotbarService hotbarService;
    private final Hotbar hotbar;

    @Inject
    public HeroSelectionLeaveEventListener(
            MenuService menuService,
            HotbarService hotbarService,
            @LobbyPlayerBinding Hotbar hotbar
    ) {
        this.menuService = menuService;
        this.hotbarService = hotbarService;
        this.hotbar = hotbar;
    }

    @EventHandler
    public void onHeroSelectionLeave(HeroSelectionLeaveEvent event) {
        Player player = event.getPlayer();
        this.menuService.closeMenu(player);
        this.hotbarService.giveHotbar(player, this.hotbar);
    }
}
