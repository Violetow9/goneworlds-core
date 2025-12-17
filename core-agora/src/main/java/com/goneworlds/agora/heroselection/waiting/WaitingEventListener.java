package com.goneworlds.agora.heroselection.waiting;

import com.goneworlds.agora.heroselection.ready.UnreadyEvent;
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
 * Created by Violetow9 on 12/17/25
 */

@Singleton
public class WaitingEventListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(WaitingEventListener.class);

    private final MenuService menuService;
    private final WaitingMenuAdapter waitingMenuAdapter;

    @Inject
    public WaitingEventListener(
            MenuService menuService,
            WaitingMenuAdapter waitingMenuAdapter
    ) {
        this.menuService = menuService;
        this.waitingMenuAdapter = waitingMenuAdapter;
    }

    @EventHandler
    public void onUnready(UnreadyEvent event) {
        Player player = event.getPlayer();

        Menu menu = this.menuService.getMenu(player).orElseThrow(() -> {
            LOGGER.warn("Menu not found for player {}", player.getName());
            return new IllegalStateException("Menu not found");
        });

        this.waitingMenuAdapter.handleOpen(player, menu);
    }
}
