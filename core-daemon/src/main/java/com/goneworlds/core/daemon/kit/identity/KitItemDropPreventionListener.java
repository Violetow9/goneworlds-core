package com.goneworlds.core.daemon.kit.identity;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.inventory.ItemStack;

@Singleton
public class KitItemDropPreventionListener implements Listener {
    private final KitItemIdentityService kitItemIdentityService;

    @Inject
    public KitItemDropPreventionListener(KitItemIdentityService kitItemIdentityService) {
        this.kitItemIdentityService = kitItemIdentityService;
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onDropItem(PlayerDropItemEvent event) {
        ItemStack item = event.getItemDrop().getItemStack();

        if (this.kitItemIdentityService.isKitItem(item)
                && !this.kitItemIdentityService.isDroppable(item)) {
            event.setCancelled(true);
        }
    }
}
