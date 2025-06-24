package com.goneworlds.core.daemon.team;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

/**
 * Created by Violetow9 on 5/27/25
 */

public class BukkitTeamMessageBroadcaster implements TeamMessageBroadcaster {
    private final PlayerAdapter playerAdapter;

    @Inject
    public BukkitTeamMessageBroadcaster(PlayerAdapter playerAdapter) {
        this.playerAdapter = playerAdapter;
    }

    @Override
    public void broadcastMessage(@NotNull Team team, @NotNull Component message) {
        this.forEachPlayer(team, player -> player.sendMessage(message));
    }

    @Override
    public void broadcastActionBar(@NotNull Team team, @NotNull Component actionBarMessage) {
        this.forEachPlayer(team, player -> player.sendActionBar(actionBarMessage));
    }

    @Override
    public void broadcastTitle(@NotNull Team team, @NotNull Title title) {
        this.forEachPlayer(team, player -> player.showTitle(title));
    }

    private void forEachPlayer(@NotNull Team team, @NotNull Consumer<Player> action) {
        for (GamePlayer gamePlayer : team.players().online()) {
            Player bukkitPlayer = this.playerAdapter.fromUuid(gamePlayer.id()).orElse(null);
            if (bukkitPlayer == null || !bukkitPlayer.isConnected()) {
                continue;
            }
            action.accept(bukkitPlayer);
        }
    }
}
