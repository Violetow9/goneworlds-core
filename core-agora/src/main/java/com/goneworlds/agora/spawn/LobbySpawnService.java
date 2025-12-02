package com.goneworlds.agora.spawn;

import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/2/25
 */

public class LobbySpawnService {
    private final LobbySpawn spawn;

    @Inject
    public LobbySpawnService(LobbySpawn spawn) {
        this.spawn = spawn;
    }

    public void teleportToSpawn(@NotNull Player player) {
        player.teleportAsync(
                this.spawn.spawnLocation(),
                PlayerTeleportEvent.TeleportCause.PLUGIN
        );
    }
}
