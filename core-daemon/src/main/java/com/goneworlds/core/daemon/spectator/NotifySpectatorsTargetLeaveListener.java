package com.goneworlds.core.daemon.spectator;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collection;
import java.util.UUID;

/**
 * Created by Violetow9 on 1/28/25
 */

@Singleton
public class NotifySpectatorsTargetLeaveListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(NotifySpectatorsTargetLeaveListener.class);

    private final PlayerAdapter playerAdapter;
    private final SpectatorRepository spectatorRepository;

    @Inject
    public NotifySpectatorsTargetLeaveListener(
            PlayerAdapter playerAdapter,
            SpectatorRepository spectatorRepository
    ) {
        this.playerAdapter = playerAdapter;
        this.spectatorRepository = spectatorRepository;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        Collection<UUID> spectators = this.spectatorRepository
                .getSpectatorsByTarget(player.getUniqueId());
        if (spectators.isEmpty()) {
            return;
        }

        for (UUID spectatorId : spectators) {
            Player spectator = this.playerAdapter.fromUuid(spectatorId).orElse(null);
            if (spectator == null || !spectator.isConnected()) {
                LOGGER.warn("Spectator not found for player {}", spectatorId);
                continue;
            }
            spectator.sendMessage(Component.text("The player you were spectating has left the game", NamedTextColor.RED));
        }
    }
}
