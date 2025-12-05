package com.goneworlds.agora.heroselection.clear;

import com.goneworlds.agora.heroselection.HeroSelectionMember;
import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 9/26/25
 */

@Singleton
public class ClearEventListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(ClearEventListener.class);

    private final MenuService menuService;

    @Inject
    public ClearEventListener(MenuService menuService) {
        this.menuService = menuService;
    }

    @EventHandler
    public void onClear(ClearEvent event) {
        Player player = event.getPlayer();
        HeroSelectionMember member = event.getMember();

        Menu menu = this.menuService.getMenu(player).orElseThrow(() -> {
            LOGGER.warn("No menu found for player {}", player.getUniqueId());
            return new IllegalStateException("Menu not found");
        });

        for (int i = 1; i < member.selectedHeroes().size(); i++) {
            menu.remove(i, member.column());
        }

        member.clearSelection();
    }
}
