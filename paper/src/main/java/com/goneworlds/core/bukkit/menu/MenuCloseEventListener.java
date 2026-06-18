package com.goneworlds.core.bukkit.menu;

import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;

/**
 * Created by Violetow9 (Paquito) on 22/05/2024
 */

public class MenuCloseEventListener implements Listener {
    private final MenuRepository menuRepository;
    private final MenuCloseService menuCloseService;

    @Inject
    public MenuCloseEventListener(
            MenuRepository menuRepository,
            MenuCloseService menuCloseService
    ) {
        this.menuRepository = menuRepository;
        this.menuCloseService = menuCloseService;
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onClose(InventoryCloseEvent event) {
        if (!(event.getPlayer() instanceof Player player)) {
            return;
        }

        MenuEntry menuEntry = this.menuRepository.findByPlayerId(player.getUniqueId()).orElse(null);
        if (menuEntry == null) {
            return;
        }

        this.menuCloseService.handleClose(player, menuEntry, event.getReason());
    }
}
