package com.goneworlds.core.bukkit.hotbar;

import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonClickContext;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerQuitEvent;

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

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.hotbarRepository.removeHotbar(event.getPlayer().getUniqueId());
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onClick(InventoryClickEvent event) {
        UUID playerId = event.getWhoClicked().getUniqueId();
        HotbarEntry entry = this.hotbarRepository.getHotbar(playerId).orElse(null);
        if (entry == null) {
            return;
        }
        if (entry.hotbar().allowItemInteraction()) {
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

        HotbarEntry entry = this.hotbarRepository.getHotbar(playerId).orElse(null);
        if (entry == null) {
            return;
        }

        int itemSlot = player.getInventory().getHeldItemSlot();
        HotbarButtonAdapter button = entry.contents().get(itemSlot).orElse(null);

        if (button == null) {
            return;
        }

        HotbarButtonClickContext clickContext = new HotbarButtonClickContext(player, event.getAction());
        button.onClick(clickContext);

        event.setCancelled(true);

        event.setUseItemInHand(Event.Result.DENY);
        event.setUseInteractedBlock(Event.Result.DENY);
    }
}
