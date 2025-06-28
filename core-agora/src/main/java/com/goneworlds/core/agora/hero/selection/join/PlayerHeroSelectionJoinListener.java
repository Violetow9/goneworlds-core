package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 28/06/2025
 */

public class PlayerHeroSelectionJoinListener implements Listener {
    private final HotbarService hotbarService;

    @Inject
    public PlayerHeroSelectionJoinListener(
            HotbarService hotbarService
    ) {
        this.hotbarService = hotbarService;
    }

    @EventHandler
    public void onJoin(HeroSelectionJoinEvent event) {
        Player player = event.getPlayer();
        this.hotbarService.removeHotbar(player);
    }
}
