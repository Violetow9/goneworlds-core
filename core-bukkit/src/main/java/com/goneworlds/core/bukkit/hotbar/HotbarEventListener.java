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
import java.util.function.Consumer;

/**
 * Created by Violetow9 on 08/12/2024
 */

public class HotbarEventListener implements Listener {
    private final HotbarContentsRepository hotbarContentsRepository;

    @Inject
    public HotbarEventListener(HotbarContentsRepository hotbarContentsRepository) {
        this.hotbarContentsRepository = hotbarContentsRepository;
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onClick(InventoryClickEvent event) {
        UUID playerId = event.getWhoClicked().getUniqueId();
        if (this.hotbarContentsRepository.contains(playerId)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onInteract(PlayerInteractEvent event) {
        if (!event.getAction().isRightClick()) {
            return;
        }

        Player player = event.getPlayer();
        UUID userId = player.getUniqueId();

        HotbarContents contents = this.hotbarContentsRepository.get(userId).orElse(null);
        if (contents == null) {
            return;
        }

        int itemSlot = player.getInventory().getHeldItemSlot();
        Consumer<HotbarButtonClickContext> clickConsumer = contents.get(itemSlot).orElse(null);
        if (clickConsumer == null) {
            return;
        }

        HotbarButtonClickContext clickContext = new HotbarButtonClickContext(player, event.getAction());
        clickConsumer.accept(clickContext);

        event.setCancelled(true);

        event.setUseItemInHand(Event.Result.DENY);
        event.setUseInteractedBlock(Event.Result.DENY);
    }
}
