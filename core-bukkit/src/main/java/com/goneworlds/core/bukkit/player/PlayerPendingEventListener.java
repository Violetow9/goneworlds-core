package com.goneworlds.core.bukkit.player;

import com.google.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * Created by Violetow9 on 7/1/25
 */

public class PlayerPendingEventListener implements Listener {
    private final PlayerPendingService playerPendingService;

    @Inject
    public PlayerPendingEventListener(PlayerPendingService playerPendingService) {
        this.playerPendingService = playerPendingService;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.playerPendingService.removePending(event.getPlayer().getUniqueId());
    }
}
