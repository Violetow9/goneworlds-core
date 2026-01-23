package com.goneworlds.core.daemon.revive.display;

import com.google.inject.Inject;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 2/18/25
 */

public class ReviveDisplayDetectionListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReviveDisplayDetectionListener.class);

    private final ReviveDisplayRepository reviveDisplayRepository;
    private final ReviveDisplayClickService reviveDisplayClickService;

    @Inject
    public ReviveDisplayDetectionListener(
            ReviveDisplayRepository reviveDisplayRepository,
            ReviveDisplayClickService reviveDisplayClickService
    ) {
        this.reviveDisplayRepository = reviveDisplayRepository;
        this.reviveDisplayClickService = reviveDisplayClickService;
    }

    @EventHandler
    public void onInteract(PlayerInteractEntityEvent event) {
        Player player = event.getPlayer();
        Entity entity = event.getRightClicked();

        LOGGER.info("Player {} interacted with entity {}", player.getName(), entity.getUniqueId());

        ReviveDisplayEntry entry = this.reviveDisplayRepository
                .findByPlayerId(player.getUniqueId())
                .orElse(null);
        if (entry == null) {
            return;
        }

        LOGGER.info("Player {} has revive display entry", player.getName());

        ReviveDisplay display = entry.teammateDisplays().values().stream()
                .filter(reviveDisplay -> reviveDisplay.entity().getUniqueId().equals(entity.getUniqueId()))
                .findFirst()
                .orElse(null);
        if (display == null) {
            return;
        }

        LOGGER.info("Player {} clicked on revive display {}", player.getName(), display);

        event.setCancelled(true);
        this.reviveDisplayClickService.clickOnDisplay(entry, display);
    }
}
