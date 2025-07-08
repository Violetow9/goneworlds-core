package com.goneworlds.core.bukkit.hotbar;

import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEvent;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/12/2024
 */

public class HotbarEventListener implements Listener {
    private final HotbarRepository hotbarRepository;

    @Inject
    public HotbarEventListener(HotbarRepository hotbarRepository) {
        this.hotbarRepository = hotbarRepository;
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onClick(InventoryClickEvent event) {
        UUID playerId = event.getWhoClicked().getUniqueId();
        Hotbar hotbar = this.hotbarRepository.getHotbar(playerId).orElse(null);
        if (hotbar == null) {
            return;
        }
        if (hotbar.allowItemInteraction()) {
            return;
        }
        event.setCancelled(true);
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onInteract(PlayerInteractEvent event) {
        if (!event.getAction().isRightClick()) {
            return;
        }

        Player player = event.getPlayer();
        UUID playerId = player.getUniqueId();

        Hotbar hotbar = this.hotbarRepository.getHotbar(playerId).orElse(null);
        if (hotbar == null) {
            return;
        }

        int itemSlot = player.getInventory().getHeldItemSlot();
        HotbarButton button = hotbar.contents().get(itemSlot).orElse(null);

        if (button == null) {
            return;
        }

        HotbarButtonClickContext clickContext = new HotbarButtonClickContext(player, event.getAction());
        button.clickConsumer().accept(clickContext);

        event.setCancelled(true);

        event.setUseItemInHand(Event.Result.DENY);
        event.setUseInteractedBlock(Event.Result.DENY);
    }
}
