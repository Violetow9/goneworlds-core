package com.goneworlds.core.daemon.revive.eligibility;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 2/10/25
 */

@RequiredArgsConstructor
public class OnlineReviveEligibilityChecker implements ReviveEligibilityChecker {
    private static final Logger LOGGER = LoggerFactory.getLogger(OnlineReviveEligibilityChecker.class);

    private final PlayerAdapter playerAdapter;

    @Override
    public boolean canRevive(@NotNull ReviveEntry entry) {
        Player initiatorPlayer = this.playerAdapter.fromUuid(entry.initiator().id()).orElse(null);
        if (initiatorPlayer == null || !initiatorPlayer.isConnected()) {
            LOGGER.info("Revive initiator {} is offline", entry.initiator().id());
            return false;
        }

        Player targetPlayer = this.playerAdapter.fromUuid(entry.target().id()).orElse(null);
        if (targetPlayer == null || !targetPlayer.isConnected()) {
            LOGGER.info("Revive target {} is offline", entry.target().id());
            return false;
        }

        return true;
    }
}
