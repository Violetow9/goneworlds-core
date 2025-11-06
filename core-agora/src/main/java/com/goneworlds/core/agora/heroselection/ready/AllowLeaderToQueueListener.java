package com.goneworlds.core.agora.heroselection.ready;

import com.goneworlds.core.agora.heroselection.HeroSelection;
import com.goneworlds.core.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 10/10/25
 */

public class AllowLeaderToQueueListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(AllowLeaderToQueueListener.class);

    private final MenuService menuService;
    private final HeroSelectionRepository heroSelectionRepository;
    private final MenuButton readyButton;

    @Inject
    public AllowLeaderToQueueListener(
            MenuService menuService,
            HeroSelectionRepository heroSelectionRepository,
            @ReadyBinding MenuButton readyButton
    ) {
        this.menuService = menuService;
        this.heroSelectionRepository = heroSelectionRepository;
        this.readyButton = readyButton;
    }

    @EventHandler
    public void onAllowLeaderToQueue(AllowLeaderToQueueEvent event) {
        Player player = event.getPlayer();

        HeroSelection heroSelection = this.heroSelectionRepository
                .getByPlayerId(player.getUniqueId())
                .orElse(null);

        if (heroSelection == null) {
            LOGGER.warn("HeroSelection not found for player {}", player.getName());
            return;
        }

        Menu menu = this.menuService.getMenu(player).orElse(null);
        if (menu == null) {
            LOGGER.warn("Menu not found for player {}", player.getName());
            return;
        }

        menu.set(5, 4, this.readyButton);
    }
}
