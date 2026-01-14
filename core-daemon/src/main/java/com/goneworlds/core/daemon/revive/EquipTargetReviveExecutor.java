package com.goneworlds.core.daemon.revive;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Executor that equips the revived player with a minimal kit (leather armor + stone sword).
 */

@RequiredArgsConstructor
public class EquipTargetReviveExecutor implements ReviveExecutor {
    private static final Logger LOGGER = LoggerFactory.getLogger(EquipTargetReviveExecutor.class);

    private final PlayerAdapter playerAdapter;

    @Override
    public void revive(@NotNull ReviveEntry reviveEntry) {
        GamePlayer target = reviveEntry.target();

        Player targetPlayer = this.playerAdapter.fromUuid(target.id()).orElse(null);
        if (targetPlayer == null || !targetPlayer.isConnected()) {
            LOGGER.warn("Target player {} is not connected, cannot equip", target.name());
            return;
        }

        PlayerInventory inventory = targetPlayer.getInventory();

        // Clear inventory first
        inventory.clear();

        // Give leather armor set
        inventory.setHelmet(new ItemStack(Material.LEATHER_HELMET));
        inventory.setChestplate(new ItemStack(Material.LEATHER_CHESTPLATE));
        inventory.setLeggings(new ItemStack(Material.LEATHER_LEGGINGS));
        inventory.setBoots(new ItemStack(Material.LEATHER_BOOTS));

        // Give stone sword
        inventory.addItem(new ItemStack(Material.STONE_SWORD));

        LOGGER.info("Equipped player {} with revival kit", target.name());
    }
}
