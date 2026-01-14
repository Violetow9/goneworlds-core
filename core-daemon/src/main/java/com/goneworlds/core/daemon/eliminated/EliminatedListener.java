package com.goneworlds.core.daemon.eliminated;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerAttemptPickupItemEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;

/**
 * Created by Violetow9 on 04/01/2025
 */

@Singleton
public class EliminatedListener implements Listener {
    private final EliminatedService eliminatedService;

    @Inject
    public EliminatedListener(EliminatedService eliminatedService) {
        this.eliminatedService = eliminatedService;
    }

    @EventHandler
    public void onBreakBlock(BlockBreakEvent event) {
        if (this.eliminatedService.isEliminated(event.getPlayer().getUniqueId())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        if (this.eliminatedService.isEliminated(event.getPlayer().getUniqueId())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if (this.eliminatedService.isEliminated(event.getPlayer().getUniqueId())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onPickup(PlayerAttemptPickupItemEvent event) {
        if (this.eliminatedService.isEliminated(event.getPlayer().getUniqueId())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onDrop(PlayerDropItemEvent event) {
        if (this.eliminatedService.isEliminated(event.getPlayer().getUniqueId())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onDamage(EntityDamageEvent event) {
        if (this.eliminatedService.isEliminated(event.getEntity().getUniqueId())) {
            event.setCancelled(true);
        }
    }
}
