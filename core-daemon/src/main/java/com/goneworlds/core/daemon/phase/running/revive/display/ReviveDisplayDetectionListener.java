package com.goneworlds.core.daemon.phase.running.revive.display;

import com.google.inject.Inject;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;

/**
 * Created by Violetow9 on 2/18/25
 */

public class ReviveDisplayDetectionListener implements Listener {
    private final ReviveDisplayRepository reviveDisplayRepository;

    @Inject
    public ReviveDisplayDetectionListener(ReviveDisplayRepository reviveDisplayRepository) {
        this.reviveDisplayRepository = reviveDisplayRepository;
    }

    @EventHandler
    public void onInteract(PlayerInteractEntityEvent event) {
        Player player = event.getPlayer();
        Entity entity = event.getRightClicked();

        ReviveDisplayEntry reviveDisplayEntry = this.reviveDisplayRepository.findByPlayerId(player.getUniqueId()).orElse(null);
        if (reviveDisplayEntry == null) {
            return;
        }

        ReviveDisplay reviveDisplay = reviveDisplayEntry.displays().get(entity.getUniqueId());
        if (reviveDisplay == null) {
            return;
        }

        event.setCancelled(true);
        reviveDisplay.clickHandler().handleClick(reviveDisplayEntry.initiator());
    }
}
