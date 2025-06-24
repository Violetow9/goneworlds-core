package com.goneworlds.core.hermes.player.initialserver;

import com.google.inject.Inject;
import com.velocitypowered.api.event.Continuation;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.player.PlayerChooseInitialServerEvent;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;

import java.util.UUID;

/**
 * Created by Violetow9 (Paquito) on 29/02/2024
 */

public class InitialServerEventListener {
    private static final Component NO_INITIAL_SERVER_FOUND = Component.text("No initial server found", NamedTextColor.RED, TextDecoration.BOLD);
    private static final Component INTERNAL_ERROR = Component.text("Internal error", NamedTextColor.RED, TextDecoration.BOLD);

    private final ProxyServer proxyServer;
    private final InitialServerService initialServerService;

    @Inject
    public InitialServerEventListener(
            ProxyServer proxyServer,
            InitialServerService initialServerService
    ) {
        this.proxyServer = proxyServer;
        this.initialServerService = initialServerService;
    }

    @Subscribe
    public void onFindInitialServer(PlayerChooseInitialServerEvent event, Continuation continuation) {
        Player player = event.getPlayer();
        UUID playerId = player.getUniqueId();

        try {
            InitialServer initialServer = this.initialServerService.findInitialServer(playerId);
            RegisteredServer server = this.proxyServer.getServer(initialServer.id())
                    .orElseThrow(() -> new IllegalArgumentException("No server found for initial server " + initialServer.id()));
            event.setInitialServer(server);
            continuation.resume();
            return;
        } catch (IllegalArgumentException e) {
            player.disconnect(NO_INITIAL_SERVER_FOUND);
        } catch (Exception e) {
            player.disconnect(INTERNAL_ERROR);
        }

        continuation.resume();
    }
}
