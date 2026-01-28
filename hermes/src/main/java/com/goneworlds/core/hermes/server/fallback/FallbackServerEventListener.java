package com.goneworlds.core.hermes.server.fallback;

import com.google.inject.Inject;
import com.velocitypowered.api.event.Continuation;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.player.KickedFromServerEvent;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 05/01/2025
 */

public class FallbackServerEventListener {
    private static final Logger LOGGER = LoggerFactory.getLogger(FallbackServerEventListener.class);

    private final ProxyServer proxyServer;
    private final FallbackServerService fallbackServerService;

    @Inject
    public FallbackServerEventListener(
            ProxyServer proxyServer,
            FallbackServerService fallbackServerService
    ) {
        this.proxyServer = proxyServer;
        this.fallbackServerService = fallbackServerService;
    }

    @Subscribe
    public void onKick(KickedFromServerEvent event, Continuation continuation) {
        Player player = event.getPlayer();
        LOGGER.info("Player {} was kicked from server {}",
                player.getUsername(), event.getServer().getServerInfo().getName()
        );

        String fallbackServerId = this.fallbackServerService.findFallbackServer(player.getUniqueId());
        RegisteredServer fallbackServer = this.proxyServer.getServer(fallbackServerId)
                .orElseThrow(() -> new IllegalArgumentException("Server not found"));

        LOGGER.info("Redirecting player {} to fallback server {}",
                player.getUsername(), fallbackServer.getServerInfo().getName()
        );
        event.setResult(KickedFromServerEvent.RedirectPlayer.create(
                fallbackServer,
                Component.text("You have been redirected to another server", NamedTextColor.RED))
        );

        continuation.resume();
    }
}
