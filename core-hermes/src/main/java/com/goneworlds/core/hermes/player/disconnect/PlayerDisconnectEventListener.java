package com.goneworlds.core.hermes.player.disconnect;

import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.DisconnectEvent;

import java.util.UUID;

/**
 * Created by Violetow9 (Paquito) on 3/1/24
 */

public class PlayerDisconnectEventListener {
    private final PlayerDisconnectService playerDisconnectService;

    @Inject
    public PlayerDisconnectEventListener(PlayerDisconnectService playerDisconnectService) {
        this.playerDisconnectService = playerDisconnectService;
    }

    @Subscribe
    public void onDisconnect(DisconnectEvent event) {
        UUID playerId = event.getPlayer().getUniqueId();
        DisconnectEvent.LoginStatus status = event.getLoginStatus();
        this.playerDisconnectService.disconnect(playerId, status);
    }
}
