package com.goneworlds.core.daemon.player;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

@Singleton
public class GamePlayerPrepareService {
    private final PlayerAdapter playerAdapter;

    @Inject
    public GamePlayerPrepareService(PlayerAdapter playerAdapter) {
        this.playerAdapter = playerAdapter;
    }

    public void preparePlayer(@NotNull GamePlayer gamePlayer, @NotNull GamePlayerPrepareStrategy strategy) {
        Player player = this.playerAdapter.fromUuid(gamePlayer.id()).orElse(null);
        if (player == null || !player.isConnected()) {
            throw new IllegalStateException("Player " + gamePlayer.id() + " is not connected");
        }
        strategy.preparePlayer(player, gamePlayer);
    }
}
