package com.goneworlds.core.daemon.spectator;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.daemon.phase.PhaseConfig;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * Async task that monitors distance between spectators and their targets.
 * When a spectator moves too far from their target, they are teleported back.
 * <p>
 * This task runs asynchronously to avoid blocking the main thread, but must
 * properly synchronize when accessing Bukkit API that requires main thread access.
 * <p>
 * Created by Violetow9 on 1/28/25
 * Updated: Thread-safety improvements
 */
public class SpectatorTargetDistanceCheckTask implements Runnable {
    private static final Logger LOGGER = LoggerFactory.getLogger(SpectatorTargetDistanceCheckTask.class);

    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final PhaseConfig phaseConfig;
    private final SpectatorRepository spectatorRepository;

    @Inject
    public SpectatorTargetDistanceCheckTask(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            PhaseConfig phaseConfig,
            SpectatorRepository spectatorRepository
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.phaseConfig = phaseConfig;
        this.spectatorRepository = spectatorRepository;
    }

    @Override
    public void run() {
        Set<Map.Entry<UUID, GamePlayer>> entries = this.spectatorRepository.getEntries();

        if (entries.isEmpty()) {
            return;
        }

        // Collect location data synchronously on main thread
        // We need to do this because Player.getLocation() is not thread-safe
        Map<UUID, LocationData> locationDataMap = new HashMap<>();

        this.taskService.newSyncTask(() -> {
            for (Map.Entry<UUID, GamePlayer> entry : entries) {
                UUID spectatorId = entry.getKey();
                GamePlayer targetGamePlayer = entry.getValue();

                Player spectator = this.playerAdapter.fromUuid(spectatorId).orElse(null);
                if (spectator == null || !spectator.isConnected()) {
                    continue;
                }

                Player target = this.playerAdapter.fromUuid(targetGamePlayer.id()).orElse(null);
                if (target == null || !target.isConnected()) {
                    continue;
                }

                // Safely get locations on main thread
                try {
                    Location spectatorLoc = spectator.getLocation();
                    Location targetLoc = target.getLocation();

                    // Store the data for async processing
                    locationDataMap.put(spectatorId, new LocationData(
                            spectatorLoc,
                            targetLoc,
                            target.getName(),
                            targetGamePlayer
                    ));
                } catch (Exception e) {
                    LOGGER.error("Error getting location for spectator {} or target {}",
                            spectatorId, targetGamePlayer.id(), e);
                }
            }

            this.taskService.newAsyncTask(() -> processDistanceChecks(locationDataMap)).execute();
        }).execute();
    }

    /**
     * Process distance checks asynchronously after locations have been gathered.
     * This method runs async and only uses thread-safe operations.
     */
    private void processDistanceChecks(Map<UUID, LocationData> locationDataMap) {
        for (Map.Entry<UUID, LocationData> entry : locationDataMap.entrySet()) {
            UUID spectatorId = entry.getKey();
            LocationData data = entry.getValue();

            try {
                // Calculate distance (thread-safe operation)
                double distance = data.spectatorLocation.distance(data.targetLocation);

                if (distance > this.phaseConfig.running().spectator().maxTargetDistance()) {
                    this.taskService.newSyncTask(() -> {
                        Player spectator = this.playerAdapter.fromUuid(spectatorId).orElse(null);
                        if (spectator != null && spectator.isConnected()) {
                            spectator.sendMessage(
                                    Component.text("You can't go too far from ", NamedTextColor.WHITE)
                                            .appendSpace()
                                            .append(Component.text(data.targetName, NamedTextColor.RED))
                            );
                            spectator.teleportAsync(data.targetLocation);
                        }
                    }).execute();
                }
            } catch (Exception e) {
                LOGGER.error("Error processing distance check for spectator {}", spectatorId, e);
            }
        }
    }

    /**
     * Data holder for location information gathered from the main thread.
     * Immutable to ensure thread-safety.
     */
    private record LocationData(
            Location spectatorLocation,
            Location targetLocation,
            String targetName,
            GamePlayer targetGamePlayer
    ) {
    }
}