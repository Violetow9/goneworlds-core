package com.goneworlds.core.daemon.phase.running.combatlogger;

import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Zombie;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Objects;
import java.util.UUID;

/**
 * Created by Violetow9 on 1/29/25
 */

@RequiredArgsConstructor
public class ZombieCombatLoggerEntity implements CombatLoggerEntity {
    private final Zombie zombie;

    @NotNull
    @Override
    public UUID getId() {
        return this.zombie.getUniqueId();
    }

    @NotNull
    @Override
    public Location getLocation() {
        return this.zombie.getLocation();
    }

    @Override
    public @NotNull String getName() {
        return this.zombie.getName();
    }

    @Override
    public void customName(@NotNull Component name) {
        this.zombie.customName(name);
    }

    @Override
    public double getHealth() {
        return this.zombie.getHealth();
    }

    @Override
    public double getMaxHealth() {
        return Objects.requireNonNull(this.zombie.getAttribute(Attribute.MAX_HEALTH)).getValue();
    }

    @NotNull
    @Override
    public Vector getVelocity() {
        return this.zombie.getVelocity();
    }

    @Override
    public @Nullable ItemStack getHelmet() {
        return this.zombie.getEquipment().getHelmet();
    }

    @Override
    public @Nullable ItemStack getChestplate() {
        return this.zombie.getEquipment().getChestplate();
    }

    @Override
    public @Nullable ItemStack getLeggings() {
        return this.zombie.getEquipment().getLeggings();
    }

    @Override
    public @Nullable ItemStack getBoots() {
        return this.zombie.getEquipment().getBoots();
    }

    @NotNull
    @Override
    public Collection<PotionEffect> getPotionEffects() {
        return this.zombie.getActivePotionEffects();
    }

    @Override
    public void remove() {
        this.zombie.remove();
    }
}
