package com.goneworlds.core.daemon.spectator;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/28/25
 */

@Singleton
public class SpectatorLeaveListener implements Listener {
    private final SpectatorService spectatorService;

    @Inject
    public SpectatorLeaveListener(SpectatorService spectatorService) {
        this.spectatorService = spectatorService;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        UUID playerId = event.getPlayer().getUniqueId();
        this.spectatorService.removeSpectator(playerId);
    }
}
