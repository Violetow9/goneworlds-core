package com.goneworlds.core.daemon.phase.running.spectator;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.UUID;

/**
 * Created by Violetow9 on 1/28/25
 */

public class SpectatorTargetDistanceCheckTask implements Runnable {
    private static final Logger LOGGER = LoggerFactory.getLogger(SpectatorTargetDistanceCheckTask.class);

    private final PlayerAdapter playerAdapter;
    private final SpectatorConfig spectatorConfig;
    private final SpectatorRepository spectatorRepository;

    @Inject
    public SpectatorTargetDistanceCheckTask(
            PlayerAdapter playerAdapter,
            SpectatorConfig spectatorConfig,
            SpectatorRepository spectatorRepository
    ) {
        this.playerAdapter = playerAdapter;
        this.spectatorConfig = spectatorConfig;
        this.spectatorRepository = spectatorRepository;
    }

    @Override
    public void run() {
        for (Map.Entry<UUID, GamePlayer> entry : this.spectatorRepository.getEntries()) {
            UUID spectatorId = entry.getKey();
            GamePlayer targetGamePlayer = entry.getValue();

            Player player = this.playerAdapter.fromUuid(spectatorId).orElse(null);
            if (player == null || !player.isConnected()) {
                LOGGER.warn("Could not find online player for {}", spectatorId);
                continue;
            }

            Player target = this.playerAdapter.fromUuid(targetGamePlayer.id()).orElse(null);
            if (target == null || !target.isConnected()) {
                LOGGER.warn("Spectator target not found for player {}", targetGamePlayer.name());
                continue;
            }

            Location targetLocation = target.getLocation();
            double distance = player.getLocation().distance(targetLocation);
            if (distance > this.spectatorConfig.maxTargetDistance()) {
                player.sendMessage(Component.text("You can't go too far from", NamedTextColor.WHITE)
                        .append(Component.space())
                        .append(Component.text(target.getName(), NamedTextColor.RED)));
                player.teleportAsync(targetLocation);
            }
        }
    }
}
