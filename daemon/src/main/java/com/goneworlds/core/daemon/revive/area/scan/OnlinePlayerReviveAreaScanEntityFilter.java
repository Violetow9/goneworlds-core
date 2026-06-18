package com.goneworlds.core.daemon.revive.area.scan;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 4/4/25
 */

@Singleton
public class OnlinePlayerReviveAreaScanEntityFilter implements ReviveAreaScanEntityFilter {
    private final PlayerAdapter playerAdapter;

    @Inject
    public OnlinePlayerReviveAreaScanEntityFilter(PlayerAdapter playerAdapter) {
        this.playerAdapter = playerAdapter;
    }

    @Override
    public boolean shouldIncludeEntity(@NotNull UUID entityId) {
        Player player = this.playerAdapter.fromUuid(entityId).orElse(null);
        return player != null && player.isConnected();
    }
}
