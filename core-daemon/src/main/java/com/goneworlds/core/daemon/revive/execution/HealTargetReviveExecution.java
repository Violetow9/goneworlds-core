package com.goneworlds.core.daemon.revive.execution;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import lombok.RequiredArgsConstructor;
import org.bukkit.GameMode;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;

/**
 * Executor that heals the revived player to full health and restores their state.
 */

@RequiredArgsConstructor
public class HealTargetReviveExecution implements ReviveExecution {
    private static final Logger LOGGER = LoggerFactory.getLogger(HealTargetReviveExecution.class);

    private final PlayerAdapter playerAdapter;

    @Override
    public void revive(@NotNull ReviveEntry reviveEntry) {
        GamePlayer target = reviveEntry.target();

        Player targetPlayer = this.playerAdapter.fromUuid(target.id()).orElse(null);
        if (targetPlayer == null || !targetPlayer.isConnected()) {
            LOGGER.warn("Target player {} is not connected, cannot heal", target.name());
            return;
        }

        // Set game mode to survival
        targetPlayer.setGameMode(GameMode.SURVIVAL);

        // Heal to full health
        double maxHealth = Objects.requireNonNull(targetPlayer.getAttribute(Attribute.MAX_HEALTH)).getValue();
        targetPlayer.setHealth(maxHealth);

        // Restore food and saturation
        targetPlayer.setFoodLevel(20);
        targetPlayer.setSaturation(20f);

        // Clear all potion effects
        targetPlayer.clearActivePotionEffects();

        // Reset other states
        targetPlayer.setFireTicks(0);
        targetPlayer.setFreezeTicks(0);

        LOGGER.info("Healed player {} to full health", target.name());
    }
}
