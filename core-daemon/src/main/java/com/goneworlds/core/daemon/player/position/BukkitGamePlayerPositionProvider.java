package com.goneworlds.core.daemon.player.position;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Created by Violetow9 on 2/26/25
 */

public class BukkitGamePlayerPositionProvider implements GamePlayerPositionProvider {
    private final PlayerAdapter playerAdapter;

    @Inject
    public BukkitGamePlayerPositionProvider(PlayerAdapter playerAdapter) {
        this.playerAdapter = playerAdapter;
    }

    @Override
    public @NotNull Optional<GamePlayerPosition> getPosition(@NotNull GamePlayer gamePlayer) {
        Player player = this.playerAdapter.fromUuid(gamePlayer.id()).orElse(null);
        if (player == null || !player.isConnected()) {
            return Optional.empty();
        }
        GamePlayerPosition gamePlayerPosition = new GamePlayerPosition(
                player.getWorld().getName(),
                player.getLocation(),
                player.getEyeLocation()
        );
        return Optional.of(gamePlayerPosition);
    }
}
