package com.goneworlds.core.hermes.player;

import com.google.inject.Inject;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 (Paquito) on 09/03/2024
 */

public class PlayerAdapter {
    private final ProxyServer proxyServer;

    @Inject
    public PlayerAdapter(ProxyServer proxyServer) {
        this.proxyServer = proxyServer;
    }

    public @NotNull Optional<Player> fromUuid(@NotNull UUID uuid) {
        return this.proxyServer.getPlayer(uuid);
    }

    public @NotNull Optional<Player> fromName(@NotNull String name) {
        return this.proxyServer.getPlayer(name);
    }
}
