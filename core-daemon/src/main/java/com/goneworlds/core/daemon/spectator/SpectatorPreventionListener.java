package com.goneworlds.core.daemon.spectator;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerAttemptPickupItemEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/28/25
 */

@Singleton
public class SpectatorPreventionListener implements Listener {
    private final SpectatorRepository spectatorRepository;

    @Inject
    public SpectatorPreventionListener(SpectatorRepository spectatorRepository) {
        this.spectatorRepository = spectatorRepository;
    }

    @EventHandler
    public void onDamage(EntityDamageEvent event) {
        UUID playerId = event.getEntity().getUniqueId();
        if (this.spectatorRepository.exists(playerId)) {
            Bukkit.broadcast(Component.text("Spectator " + playerId + " tried to take damage"));
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        UUID playerId = event.getPlayer().getUniqueId();
        if (this.spectatorRepository.exists(playerId)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        UUID playerId = event.getPlayer().getUniqueId();
        if (this.spectatorRepository.exists(playerId)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        UUID playerId = event.getPlayer().getUniqueId();
        if (this.spectatorRepository.exists(playerId)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onDrop(PlayerDropItemEvent event) {
        UUID playerId = event.getPlayer().getUniqueId();
        if (this.spectatorRepository.exists(playerId)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        UUID playerId = event.getWhoClicked().getUniqueId();
        if (this.spectatorRepository.exists(playerId)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onPickup(PlayerAttemptPickupItemEvent event) {
        UUID playerId = event.getPlayer().getUniqueId();
        if (this.spectatorRepository.exists(playerId)) {
            event.setCancelled(true);
        }
    }
}
