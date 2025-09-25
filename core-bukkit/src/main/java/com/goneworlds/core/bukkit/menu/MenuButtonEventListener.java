package com.goneworlds.core.bukkit.menu;

import com.goneworlds.core.bukkit.api.menu.MenuButtonClick;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

/**
 * Created by Violetow9 (Paquito) on 5/22/24
 */

public class MenuButtonEventListener implements Listener {
    private final MenuRepository menuRepository;
    private final MenuButtonService menuButtonService;

    @Inject
    public MenuButtonEventListener(
            MenuRepository menuRepository,
            MenuButtonService menuButtonService
    ) {
        this.menuRepository = menuRepository;
        this.menuButtonService = menuButtonService;
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }

        if (event.getClickedInventory() == null) {
            return;
        }

        if (!this.menuRepository.exists(player.getUniqueId())) {
            return;
        }

        MenuButtonClick click = new MenuButtonClick(
                event.getClick(),
                event.getAction(),
                event.getSlotType(),
                event.getSlot(),
                event.getRawSlot(),
                event.getHotbarButton()
        );
        
        if (this.menuButtonService.handleClick(player, click)) {
            event.setCancelled(true);
        }
    }
}
