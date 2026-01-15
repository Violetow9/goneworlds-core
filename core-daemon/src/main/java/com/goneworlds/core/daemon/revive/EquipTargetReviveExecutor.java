package com.goneworlds.core.daemon.revive;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.kit.KitDistributionService;
import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Executor that equips the revived player with the revive kit based on their hero.
 */

@RequiredArgsConstructor
public class EquipTargetReviveExecutor implements ReviveExecutor {
    private static final Logger LOGGER = LoggerFactory.getLogger(EquipTargetReviveExecutor.class);

    private final PlayerAdapter playerAdapter;
    private final KitDistributionService kitDistributionService;

    @Override
    public void revive(@NotNull ReviveEntry reviveEntry) {
        GamePlayer target = reviveEntry.target();

        Player targetPlayer = this.playerAdapter.fromUuid(target.id()).orElse(null);
        if (targetPlayer == null || !targetPlayer.isConnected()) {
            LOGGER.warn("Target player {} is not connected, cannot equip", target.name());
            return;
        }

        this.kitDistributionService.distributeReviveKit(targetPlayer, target.heroId());

        LOGGER.info("Equipped player {} with revival kit for hero {}", target.name(), target.heroId());
    }
}
