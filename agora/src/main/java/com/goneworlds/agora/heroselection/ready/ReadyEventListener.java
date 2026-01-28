package com.goneworlds.agora.heroselection.ready;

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
 * Created by Violetow9 on 10/10/25
 */

@Singleton
public class ReadyEventListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReadyEventListener.class);

    private final MenuService menuService;
    private final ReadyMenuAdapter readyMenuAdapter;

    @Inject
    public ReadyEventListener(
            MenuService menuService,
            ReadyMenuAdapter readyMenuAdapter
    ) {
        this.menuService = menuService;
        this.readyMenuAdapter = readyMenuAdapter;
    }

    @EventHandler
    public void onReady(ReadyEvent event) {
        Player player = event.getPlayer();

        Menu menu = this.menuService.getMenu(player).orElseThrow(() -> {
            LOGGER.warn("Menu not found for player {}", player.getName());
            return new IllegalStateException("Menu not found");
        });

        this.readyMenuAdapter.handleOpen(player, menu);
    }
}
