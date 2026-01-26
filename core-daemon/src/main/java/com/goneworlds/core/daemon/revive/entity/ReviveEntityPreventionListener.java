package com.goneworlds.core.daemon.revive.entity;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

@Singleton
public class ReviveEntityPreventionListener implements Listener {
    private final ReviveEntityService reviveEntityService;

    @Inject
    public ReviveEntityPreventionListener(ReviveEntityService reviveEntityService) {
        this.reviveEntityService = reviveEntityService;
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onDamage(EntityDamageEvent event) {
        Entity entity = event.getEntity();
        if (this.reviveEntityService.findByEntityId(entity.getUniqueId()).isPresent()) {
            event.setCancelled(true);
        }
    }
}
