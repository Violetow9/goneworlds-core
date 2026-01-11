package com.goneworlds.core.daemon.phase.waiting.teleportation;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 4/29/25
 */

@Singleton
public class WaitingTeleportationListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(WaitingTeleportationListener.class);

    private final WaitingTeleportationRepository waitingTeleportationRepository;

    @Inject
    public WaitingTeleportationListener(
            WaitingTeleportationRepository waitingTeleportationRepository
    ) {
        this.waitingTeleportationRepository = waitingTeleportationRepository;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        if (this.waitingTeleportationRepository.get(event.getPlayer().getUniqueId()).isPresent()) {
            LOGGER.info("Player {} quit while teleporting", event.getPlayer().getName());
            this.waitingTeleportationRepository.remove(event.getPlayer().getUniqueId());
        }
    }
}
