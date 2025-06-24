package com.goneworlds.core.daemon.phase.running.elimination;

import lombok.RequiredArgsConstructor;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * Created by Violetow9 on 31/01/2025
 */

@RequiredArgsConstructor
public class PrepareVictimEliminationExecutor implements EliminationExecutor {
    private final Player player;

    @Override
    public void execute() {
        this.player.clearActiveItem();
        this.player.clearActivePotionEffects();
        this.player.setHealth(20);
        this.player.setFoodLevel(20);
        this.player.setSaturation(20);
        this.player.setFireTicks(0);
        this.player.setFallDistance(0);
        this.player.setVelocity(this.player.getVelocity().zero());
        this.player.setWalkSpeed(0.3f);
        this.player.setAllowFlight(true);
        this.player.setFlySpeed(0.3f);
        this.player.setGameMode(GameMode.CREATIVE);
        this.player.setCollidable(false);
        this.player.getInventory().clear();
        this.player.getInventory().setArmorContents(new ItemStack[0]);
        this.player.updateInventory();
    }
}
