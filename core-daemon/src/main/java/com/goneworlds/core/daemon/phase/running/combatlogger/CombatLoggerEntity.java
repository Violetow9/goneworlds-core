package com.goneworlds.core.daemon.phase.running.combatlogger;

import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.UUID;

/**
 * Created by Violetow9 on 1/29/25
 */

public interface CombatLoggerEntity {
    @NotNull UUID getId();

    @NotNull Location getLocation();

    @NotNull String getName();

    void customName(@NotNull Component name);

    double getHealth();

    double getMaxHealth();

    @NotNull Vector getVelocity();

    @Nullable ItemStack getHelmet();

    @Nullable ItemStack getChestplate();

    @Nullable ItemStack getLeggings();

    @Nullable ItemStack getBoots();

    @NotNull Collection<PotionEffect> getPotionEffects();

    void remove();
}
