package com.goneworlds.core.bukkit.player;

import com.google.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * Created by Violetow9 on 11/4/25
 */

public class PlayerEventListener implements Listener {
    private final PlayerService playerService;

    @Inject
    public PlayerEventListener(PlayerService playerService) {
        this.playerService = playerService;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.playerService.disconnect(event.getPlayer().getUniqueId());
    }
}
