package com.goneworlds.core.daemon.revive.entity;

import com.goneworlds.core.daemon.map.game.GameMap;
import com.goneworlds.core.daemon.phase.PhaseConfig;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.ArmorStand;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ArmorStandReviveEntitySpawner implements ReviveEntitySpawner {
    private static final Logger LOGGER = LoggerFactory.getLogger(ArmorStandReviveEntitySpawner.class);

    private final Plugin plugin;
    private final GameMap gameMap;
    private final PhaseConfig phaseConfig;

    @Inject
    public ArmorStandReviveEntitySpawner(Plugin plugin, GameMap gameMap, PhaseConfig phaseConfig) {
        this.plugin = plugin;
        this.gameMap = gameMap;
        this.phaseConfig = phaseConfig;
    }

    @Override
    public @NotNull ReviveEntity spawn(@NotNull ReviveArea area) {
        World world = this.plugin.getServer().getWorld(this.gameMap.worldName());
        if (world == null) {
            throw new IllegalStateException("World " + this.gameMap.worldName() + " not found");
        }
        LOGGER.info("Spawning ArmorStand revive entity at {}", area.entitySpawnPoint());
        Location spawnLocation = area.entitySpawnPoint().toLocation(world);
        ArmorStand entity = spawnLocation.getWorld().spawn(spawnLocation, ArmorStand.class, armorStand -> {
            configureArmorStand(armorStand);
            equipHelmet(armorStand);
        });
        return new ArmorStandReviveEntity(entity, area);
    }

    private void configureArmorStand(@NotNull ArmorStand armorStand) {
        armorStand.setInvisible(false);
        armorStand.setMarker(true);
        armorStand.setInvulnerable(true);
        armorStand.setGravity(false);
        armorStand.setBasePlate(false);
        armorStand.setPersistent(true);
        armorStand.setCanTick(false);
        armorStand.setCanMove(false);
        armorStand.setCustomNameVisible(true);
        armorStand.setVisible(true);
        armorStand.setVisibleByDefault(true);
        armorStand.customName(Component.text("L'ange de la ressurection", NamedTextColor.LIGHT_PURPLE));
    }

    private void equipHelmet(@NotNull ArmorStand armorStand) {
        Material material = Material.valueOf(this.phaseConfig.running().revive().entity().itemMaterial());
        ItemStack helmet = new ItemStack(material);

        ItemMeta meta = helmet.getItemMeta();
        //meta.setCustomModelData(this.phaseConfig.running().revive().entity().customModelData());
        helmet.setItemMeta(meta);

        armorStand.setItem(EquipmentSlot.HEAD, helmet);
    }
}
