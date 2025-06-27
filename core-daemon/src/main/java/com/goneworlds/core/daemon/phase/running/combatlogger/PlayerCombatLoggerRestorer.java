package com.goneworlds.core.daemon.phase.running.combatlogger;

import com.google.common.base.Preconditions;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 16/02/2025
 */

@RequiredArgsConstructor
public class PlayerCombatLoggerRestorer implements CombatLoggerRestorer {
    private final Player player;
    private final Scoreboard scoreboard;

    @Override
    public void restore(@NotNull CombatLogger combatLogger) {
        CombatLoggerEntity combatLoggerEntity = combatLogger.entity();

        this.player.teleportAsync(combatLoggerEntity.getLocation());

        AttributeInstance maxHealthAttribute = this.player.getAttribute(Attribute.MAX_HEALTH);
        Preconditions.checkNotNull(maxHealthAttribute);
        maxHealthAttribute.setBaseValue(combatLoggerEntity.getMaxHealth());

        this.player.setHealth(combatLoggerEntity.getHealth());
        this.player.addPotionEffects(combatLoggerEntity.getPotionEffects());
        this.player.setVelocity(combatLoggerEntity.getVelocity());

        this.player.getInventory().setHeldItemSlot(combatLogger.data().heldItemSlot());
        this.player.getInventory().setItemInMainHand(combatLogger.data().mainHandItem());
        this.player.getInventory().setItemInOffHand(combatLogger.data().offHandItem());
        this.player.getInventory().setStorageContents(combatLogger.data().inventory());

        this.player.getInventory().setHelmet(combatLogger.entity().getHelmet());
        this.player.getInventory().setChestplate(combatLogger.entity().getChestplate());
        this.player.getInventory().setLeggings(combatLogger.entity().getLeggings());
        this.player.getInventory().setBoots(combatLogger.entity().getBoots());

        this.player.updateInventory();
        this.player.sendMessage(Component.text("You have been restored!"));

        this.player.setScoreboard(this.scoreboard);
    }
}
