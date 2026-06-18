package com.goneworlds.core.bukkit.player;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 (Paquito) on 09/03/2024
 */

@Singleton
public class PlayerAdapter {
    private final Plugin plugin;

    @Inject
    public PlayerAdapter(Plugin plugin) {
        this.plugin = plugin;
    }

    public @NotNull Optional<Player> fromUuid(@NotNull UUID uuid) {
        Preconditions.checkNotNull(uuid);

        Player player = this.plugin.getServer().getPlayer(uuid);
        if (player == null || !player.isConnected()) {
            return Optional.empty();
        }
        return Optional.of(player);
    }

    public @NotNull Optional<Player> fromName(@NotNull String name) {
        Preconditions.checkNotNull(name);
        return Optional.ofNullable(this.plugin.getServer().getPlayer(name));
    }
}
