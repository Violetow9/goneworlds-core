package com.goneworlds.core.daemon.revive.execution;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.kit.KitDistributionService;
import com.goneworlds.core.daemon.passive.PassiveService;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Executor that equips the revived player with the revive kit based on their hero.
 */

@RequiredArgsConstructor
public class EquipTargetReviveExecution implements ReviveExecution {
    private static final Logger LOGGER = LoggerFactory.getLogger(EquipTargetReviveExecution.class);

    private final PlayerAdapter playerAdapter;
    private final KitDistributionService kitDistributionService;
    private final PassiveService passiveService;

    @Override
    public void revive(@NotNull ReviveEntry reviveEntry) {
        GamePlayer target = reviveEntry.target();

        Player targetPlayer = this.playerAdapter.fromUuid(target.id()).orElse(null);
        if (targetPlayer == null || !targetPlayer.isConnected()) {
            LOGGER.warn("Target player {} is not connected, cannot equip", target.name());
            return;
        }

        this.kitDistributionService.distributeKit(targetPlayer, target.hero());
        this.passiveService.applyPassive(target);

        LOGGER.info("Equipped player {} with revival kit for hero {}", target.name(), target.hero().slug());
    }
}
