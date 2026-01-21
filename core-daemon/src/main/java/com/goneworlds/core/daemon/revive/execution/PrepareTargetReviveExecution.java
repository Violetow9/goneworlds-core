package com.goneworlds.core.daemon.revive.execution;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 2/10/25
 */

@RequiredArgsConstructor
public class PrepareTargetReviveExecution implements ReviveExecution {
    private static final Logger LOGGER = LoggerFactory.getLogger(PrepareTargetReviveExecution.class);

    private final PlayerAdapter playerAdapter;
    private final EliminatedService eliminatedService;

    @Override
    public void revive(@NotNull ReviveEntry reviveEntry) {
        GamePlayer executor = reviveEntry.initiator();
        GamePlayer target = reviveEntry.target();

        Player targetPlayer = this.playerAdapter.fromUuid(target.id()).orElse(null);
        if (targetPlayer == null || !targetPlayer.isConnected()) {
            LOGGER.warn("Target player is not connected, cannot revive");
            return;
        }

        this.eliminatedService.revive(target.id());
        LOGGER.info("Player {} has been revived by {}", target.name(), executor.name());

        targetPlayer.sendMessage(Component.text("You have been revived by " + executor.name(), NamedTextColor.GREEN));

        Player executorPlayer = this.playerAdapter.fromUuid(executor.id()).orElse(null);
        if (executorPlayer != null && executorPlayer.isConnected()) {
            executorPlayer.sendMessage(Component.text("You have revived " + target.name(), NamedTextColor.GREEN));
        }
    }
}
