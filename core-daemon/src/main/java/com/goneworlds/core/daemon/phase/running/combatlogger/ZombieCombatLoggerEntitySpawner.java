package com.goneworlds.core.daemon.phase.running.combatlogger;

import com.google.common.base.Preconditions;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Zombie;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 15/02/2025
 */

public class ZombieCombatLoggerEntitySpawner implements CombatLoggerEntitySpawner<Zombie> {

    @Override
    public @NotNull Zombie spawnCombatLogger(@NotNull CombatLoggerSource source) {
        return source.getLocation().getWorld().spawn(source.getLocation(), Zombie.class, entity -> {
            entity.setSilent(true);
            entity.setAI(true);
            entity.setInvulnerable(false);
            entity.setCustomNameVisible(true);
            entity.setRemoveWhenFarAway(false);
            entity.setShouldBurnInDay(false);
            entity.setCanPickupItems(false);
            entity.setAggressive(false);
            entity.setAdult();
            entity.setAware(false);
            entity.customName(source.getDisplayName());
            entity.addPotionEffects(source.getActivePotionEffects());
            entity.setFallDistance(source.getFallDistance());
            entity.setFireTicks(source.getFireTicks());
            entity.setJumping(source.isJumping());
            entity.setVelocity(source.getVelocity());

            entity.getEquipment().setHelmet(source.getHelmet(), false);
            entity.getEquipment().setChestplate(source.getChestplate(), false);
            entity.getEquipment().setLeggings(source.getLeggings(), false);
            entity.getEquipment().setBoots(source.getBoots(), false);
            entity.getEquipment().setItemInMainHand(source.getMainHandItem(), false);
            entity.getEquipment().setItemInOffHand(source.getOffHandItem(), false);

            AttributeInstance entityMaxHealthAttribute = entity.getAttribute(Attribute.MAX_HEALTH);
            Preconditions.checkNotNull(entityMaxHealthAttribute);

            entityMaxHealthAttribute.setBaseValue(source.getMaxHealth());
            entity.setHealth(source.getHealth());
        });
    }
}
