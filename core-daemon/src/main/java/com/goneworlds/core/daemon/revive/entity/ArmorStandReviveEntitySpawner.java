package com.goneworlds.core.daemon.revive.entity;

import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

@Singleton
public class ArmorStandReviveEntitySpawner implements ReviveEntitySpawner {
    private final ReviveEntityConfig config;

    @Inject
    public ArmorStandReviveEntitySpawner(ReviveEntityConfig config) {
        this.config = config;
    }

    @Override
    public @NotNull ReviveEntity spawn(@NotNull ReviveArea area) {
        Location spawnLocation = area.entitySpawnLocation();
        ArmorStand armorStand = (ArmorStand) spawnLocation.getWorld().spawnEntity(
                spawnLocation,
                EntityType.ARMOR_STAND
        );

        configureArmorStand(armorStand);
        equipHelmet(armorStand);

        return new ArmorStandReviveEntity(armorStand, area);
    }

    private void configureArmorStand(@NotNull ArmorStand armorStand) {
        armorStand.setInvisible(true);
        armorStand.setMarker(true);
        armorStand.setInvulnerable(true);
        armorStand.setGravity(false);
        armorStand.setBasePlate(false);
        armorStand.setPersistent(false);
        armorStand.setCanTick(false);
        armorStand.setCanMove(false);
    }

    private void equipHelmet(@NotNull ArmorStand armorStand) {
        Material material = this.config.itemMaterial();
        ItemStack helmet = new ItemStack(material);

        ItemMeta meta = helmet.getItemMeta();
        meta.setCustomModelData(this.config.customModelData());
        helmet.setItemMeta(meta);

        armorStand.setItem(EquipmentSlot.HEAD, helmet);
    }
}
