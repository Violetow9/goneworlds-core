package com.goneworlds.core.hermes.player.join;

import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.player.ServerConnectedEvent;
import com.velocitypowered.api.proxy.Player;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class PlayerServerJoinEventListener {
    private final PlayerServerJoinService playerServerJoinService;

    @Inject
    public PlayerServerJoinEventListener(PlayerServerJoinService playerServerJoinService) {
        this.playerServerJoinService = playerServerJoinService;
    }

    @Subscribe
    public void onJoin(ServerConnectedEvent event) {
        Player player = event.getPlayer();
        String serverId = event.getServer().getServerInfo().getName();
        this.playerServerJoinService.playerJoinServer(player, serverId);
    }
}
