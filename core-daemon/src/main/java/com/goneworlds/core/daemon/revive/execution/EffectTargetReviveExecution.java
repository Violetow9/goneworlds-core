package com.goneworlds.core.daemon.revive.execution;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import lombok.RequiredArgsConstructor;
import org.bukkit.EntityEffect;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Executor that plays totem of undying effects when a player is revived.
 */

@RequiredArgsConstructor
public class EffectTargetReviveExecution implements ReviveExecution {
    private static final Logger LOGGER = LoggerFactory.getLogger(EffectTargetReviveExecution.class);

    private final PlayerAdapter playerAdapter;

    @Override
    public void revive(@NotNull ReviveEntry reviveEntry) {
        GamePlayer target = reviveEntry.target();

        Player targetPlayer = this.playerAdapter.fromUuid(target.id()).orElse(null);
        if (targetPlayer == null || !targetPlayer.isConnected()) {
            LOGGER.warn("Target player {} is not connected, cannot play effects", target.name());
            return;
        }

        // Play totem of undying animation (particles around the player)
        targetPlayer.playEffect(EntityEffect.PROTECTED_FROM_DEATH);

        // Play totem sound effect
        targetPlayer.getWorld().playSound(
                targetPlayer.getLocation(),
                Sound.ITEM_TOTEM_USE,
                SoundCategory.PLAYERS,
                1.0f,
                1.0f
        );

        LOGGER.info("Played revival effects for player {}", target.name());
    }
}
