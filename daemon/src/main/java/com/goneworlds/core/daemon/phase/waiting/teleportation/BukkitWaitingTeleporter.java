package com.goneworlds.core.daemon.phase.waiting.teleportation;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.map.lobby.LobbyMap;
import com.google.inject.Inject;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 4/29/25
 */

public class BukkitWaitingTeleporter implements WaitingTeleporter {
    private static final Logger LOGGER = LoggerFactory.getLogger(BukkitWaitingTeleporter.class);

    private final Plugin plugin;
    private final PlayerAdapter playerAdapter;
    private final LobbyMap lobbyMap;

    @Inject
    public BukkitWaitingTeleporter(
            Plugin plugin,
            PlayerAdapter playerAdapter,
            LobbyMap lobbyMap
    ) {
        this.plugin = plugin;
        this.playerAdapter = playerAdapter;
        this.lobbyMap = lobbyMap;
    }

    @Override
    public @NotNull CompletableFuture<Boolean> teleportToLobbySpawn(@NotNull UUID playerId) {
        World world = this.plugin.getServer().getWorld(this.lobbyMap.worldName());
        if (world == null) {
            LOGGER.error("Lobby world {} not found", this.lobbyMap.worldName());
            return CompletableFuture.completedFuture(false);
        }

        Player bukkitPlayer = this.playerAdapter.fromUuid(playerId).orElse(null);
        if (bukkitPlayer == null || !bukkitPlayer.isConnected()) {
            LOGGER.warn("Player {} is not connected", playerId);
            return CompletableFuture.completedFuture(false);
        }

        return bukkitPlayer.teleportAsync(
                this.lobbyMap.spawnPoint().toLocation(world),
                PlayerTeleportEvent.TeleportCause.PLUGIN
        );
    }
}
