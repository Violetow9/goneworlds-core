package com.goneworlds.core.daemon.phase.running.combatlogger;

import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;

/**
 * Created by Violetow9 on 16/02/2025
 */

public interface CombatLoggerSource {
    @NotNull Location getLocation();

    @NotNull Collection<PotionEffect> getActivePotionEffects();

    float getFallDistance();

    int getFireTicks();

    boolean isJumping();

    double getMaxHealth();

    double getHealth();

    @NotNull Component getDisplayName();

    @NotNull Vector getVelocity();

    @Nullable ItemStack getHelmet();

    @Nullable ItemStack getChestplate();

    @Nullable ItemStack getLeggings();

    @Nullable ItemStack getBoots();

    @Nullable ItemStack getMainHandItem();

    @Nullable ItemStack getOffHandItem();

    int getHeldItemSlot();

    @Nullable ItemStack @NotNull [] getInventoryContents();
}
