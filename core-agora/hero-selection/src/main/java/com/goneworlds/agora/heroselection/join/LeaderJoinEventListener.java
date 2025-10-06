package com.goneworlds.agora.heroselection.join;

import com.goneworlds.agora.heroselection.HeroSelectionQueueEntry;
import com.goneworlds.core.bukkit.api.menu.Menu;
import com.goneworlds.core.bukkit.api.menu.MenuAdapter;
import com.goneworlds.core.bukkit.api.menu.MenuService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 9/25/25
 */

public class LeaderJoinEventListener implements Listener {
    private final MenuService menuService;
    private final MenuAdapter menuAdapter;

    @Inject
    public LeaderJoinEventListener(
            MenuService menuService,
            @JoinBinding MenuAdapter menuAdapter
    ) {
        this.menuService = menuService;
        this.menuAdapter = menuAdapter;
    }

    @EventHandler
    public void onHeroSelectionJoinEvent(LeaderJoinEvent event) {
        Player player = event.getPlayer();
        HeroSelectionQueueEntry queueEntry = event.getQueueEntry();

        Menu menu = this.menuService.openMenu(player, this.menuAdapter);
    }
}
