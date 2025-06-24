package com.goneworlds.core.daemon.phase.running.combatlogger;

import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Optional;

/**
 * Created by Violetow9 on 16/02/2025
 */

@RequiredArgsConstructor
public class PlayerCombatLoggerSource implements CombatLoggerSource {
    private final Player player;
    private final GamePlayer gamePlayer;

    @Override
    public @NotNull Location getLocation() {
        return this.player.getLocation();
    }

    @Override
    public @NotNull Collection<PotionEffect> getActivePotionEffects() {
        return this.player.getActivePotionEffects();
    }

    @Override
    public float getFallDistance() {
        return this.player.getFallDistance();
    }

    @Override
    public int getFireTicks() {
        return this.player.getFireTicks();
    }

    @Override
    public boolean isJumping() {
        return this.player.isJumping();
    }

    @Override
    public double getMaxHealth() {
        AttributeInstance attribute = this.player.getAttribute(Attribute.MAX_HEALTH);
        if (attribute == null) {
            return player.getHealth();
        }
        return attribute.getBaseValue();
    }

    @Override
    public double getHealth() {
        return this.player.getHealth();
    }

    @Override
    public @NotNull Component getDisplayName() {
        return this.gamePlayer.teamPrefixDisplayName();
    }

    @Override
    public @NotNull Vector getVelocity() {
        return this.player.getVelocity();
    }

    @Override
    public @NotNull ItemStack getHelmet() {
        return Optional.ofNullable(this.player.getInventory().getHelmet()).orElse(ItemStack.empty());
    }

    @Override
    public @NotNull ItemStack getChestplate() {
        return Optional.ofNullable(this.player.getInventory().getChestplate()).orElse(ItemStack.empty());
    }

    @Override
    public @NotNull ItemStack getLeggings() {
        return Optional.ofNullable(this.player.getInventory().getLeggings()).orElse(ItemStack.empty());
    }

    @Override
    public @NotNull ItemStack getBoots() {
        return Optional.ofNullable(this.player.getInventory().getBoots()).orElse(ItemStack.empty());
    }

    @Override
    public @NotNull ItemStack getMainHandItem() {
        return this.player.getInventory().getItemInMainHand();
    }

    @Override
    public @NotNull ItemStack getOffHandItem() {
        return this.player.getInventory().getItemInOffHand();
    }

    @Override
    public int getHeldItemSlot() {
        return this.player.getInventory().getHeldItemSlot();
    }

    @Override
    public @Nullable ItemStack @NotNull [] getInventoryContents() {
        return this.player.getInventory().getStorageContents();
    }
}
