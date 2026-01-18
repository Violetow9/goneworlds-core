package com.goneworlds.core.hermes.player.connect;

import com.google.inject.Inject;
import com.velocitypowered.api.event.Continuation;
import com.velocitypowered.api.event.ResultedEvent;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.LoginEvent;
import com.velocitypowered.api.proxy.Player;

/**
 * Created by Violetow9 (Paquito) on 20/02/2024
 */

public class PlayerConnectEventListener {
    private final PlayerConnectService playerConnectService;

    @Inject
    public PlayerConnectEventListener(PlayerConnectService playerConnectService) {
        this.playerConnectService = playerConnectService;
    }

    @Subscribe
    public void onLogin(LoginEvent event, Continuation continuation) {
        Player player = event.getPlayer();

        ResultedEvent.ComponentResult connectResult = this.playerConnectService.connect(
                player.getUniqueId(),
                player.getUsername(),
                player.getRemoteAddress().getAddress().toString()
        );

        event.setResult(connectResult);
        continuation.resume();
    }
}
