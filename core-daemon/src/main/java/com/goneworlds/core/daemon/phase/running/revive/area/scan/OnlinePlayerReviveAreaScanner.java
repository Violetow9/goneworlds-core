package com.goneworlds.core.daemon.phase.running.revive.area.scan;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 4/4/25
 */

@RequiredArgsConstructor
public class OnlinePlayerReviveAreaScanner implements ReviveAreaScanner {
    private final PlayerAdapter playerAdapter;

    @Override
    public boolean shouldScan(@NotNull UUID entityId) {
        Player player = this.playerAdapter.fromUuid(entityId).orElse(null);
        return player != null && player.isConnected();
    }
}
