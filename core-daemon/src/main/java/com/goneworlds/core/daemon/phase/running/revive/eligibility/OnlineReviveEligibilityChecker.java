package com.goneworlds.core.daemon.phase.running.revive.eligibility;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/10/25
 */

@RequiredArgsConstructor
public class OnlineReviveEligibilityChecker implements ReviveEligibilityChecker {
    private final PlayerAdapter playerAdapter;

    @Override
    public boolean canRevive(@NotNull GamePlayer gamePlayer) {
        Player player = this.playerAdapter.fromUuid(gamePlayer.id()).orElse(null);
        return player != null && player.isConnected();
    }
}
