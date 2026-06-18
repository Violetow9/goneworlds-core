package com.goneworlds.core.daemon.revive.execution;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.map.game.GameMap;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.goneworlds.core.daemon.revive.RevivedPlayerRepository;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Executor that teleports the revived player to the air above the revive area for a battle royale style drop.
 */

@RequiredArgsConstructor
public class TeleportTargetReviveExecution implements ReviveExecution {
    private static final Logger LOGGER = LoggerFactory.getLogger(TeleportTargetReviveExecution.class);
    private static final int DROP_HEIGHT = 30;

    private final Plugin plugin;
    private final PlayerAdapter playerAdapter;
    private final GameMap gameMap;
    private final RevivedPlayerRepository revivedPlayerRepository;

    @Override
    public void revive(@NotNull ReviveEntry reviveEntry) {
        GamePlayer target = reviveEntry.target();
        ReviveArea area = reviveEntry.area();

        Player targetPlayer = this.playerAdapter.fromUuid(target.id()).orElse(null);
        if (targetPlayer == null || !targetPlayer.isConnected()) {
            LOGGER.warn("Target player {} is not connected, cannot teleport", target.name());
            return;
        }

        // Get the center of the revive area and add height for drop
        World world = this.plugin.getServer().getWorld(this.gameMap.worldName());
        if (world == null) {
            LOGGER.error("World {} not found, cannot teleport player {}", this.gameMap.worldName(), target.name());
            return;
        }
        Location dropLocation = area.getCenter().toLocation(world);
        dropLocation.setY(dropLocation.getY() + DROP_HEIGHT);

        // Track player for fall damage protection
        this.revivedPlayerRepository.add(target.id());

        // Teleport player to drop location
        targetPlayer.teleportAsync(dropLocation).thenAccept(success -> {
            if (Boolean.TRUE.equals(success)) {
                // Reset fall distance and velocity after teleport
                targetPlayer.setFallDistance(0);
                targetPlayer.setVelocity(targetPlayer.getVelocity().zero());
                LOGGER.info("Teleported player {} to drop location at height {}", target.name(), dropLocation.getY());
            } else {
                LOGGER.warn("Failed to teleport player {} to drop location", target.name());
                // Remove from tracking if teleport failed
                this.revivedPlayerRepository.remove(target.id());
            }
        });
    }
}
