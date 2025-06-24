package com.goneworlds.core.daemon.phase.running.revive;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 2/10/25
 */

@RequiredArgsConstructor
public class PrepareTargetReviveExecutor implements ReviveExecutor {
    private static final Logger LOGGER = LoggerFactory.getLogger(PrepareTargetReviveExecutor.class);

    private final PlayerAdapter playerAdapter;

    @Override
    public void revive(@NotNull GamePlayer executor, @NotNull GamePlayer target) {
        Player targetPlayer = this.playerAdapter.fromUuid(target.id()).orElse(null);
        if (targetPlayer == null || !targetPlayer.isConnected()) {
            LOGGER.warn("Target player is not connected, cannot revive");
            return;
        }
        targetPlayer.sendActionBar(Component.text("You are being revived by " + executor.name()));
    }
}
