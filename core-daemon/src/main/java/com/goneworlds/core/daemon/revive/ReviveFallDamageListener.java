package com.goneworlds.core.daemon.revive;

import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

/**
 * Listener that cancels fall damage for recently revived players.
 * Once they land (first fall damage event), they are removed from protection.
 */

public class ReviveFallDamageListener implements Listener {
    private final RevivedPlayerRepository revivedPlayerRepository;

    @Inject
    public ReviveFallDamageListener(RevivedPlayerRepository revivedPlayerRepository) {
        this.revivedPlayerRepository = revivedPlayerRepository;
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        if (event.getCause() != EntityDamageEvent.DamageCause.FALL) {
            return;
        }

        if (!this.revivedPlayerRepository.contains(player.getUniqueId())) {
            return;
        }

        // Cancel fall damage and remove protection (they've landed)
        event.setCancelled(true);
        this.revivedPlayerRepository.remove(player.getUniqueId());
    }
}
