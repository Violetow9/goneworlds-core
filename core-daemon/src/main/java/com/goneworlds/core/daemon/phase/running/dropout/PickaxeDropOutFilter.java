package com.goneworlds.core.daemon.phase.running.dropout;

import com.google.inject.Inject;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 31/01/2025
 */

public class PickaxeDropOutFilter implements DropOutFilter {
    private final Plugin plugin;

    @Inject
    public PickaxeDropOutFilter(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean shouldDropOut(@NotNull ItemStack itemStack) {
        if (itemStack.getType() == Material.DIAMOND_PICKAXE && itemStack.getItemMeta() != null) {
            PersistentDataContainer dataContainer = itemStack.getItemMeta().getPersistentDataContainer();
            NamespacedKey pickaxeKey = NamespacedKey.fromString("starting-pickaxe", this.plugin);
            return pickaxeKey == null || Boolean.FALSE.equals(dataContainer.get(pickaxeKey, PersistentDataType.BOOLEAN));
        }
        return true;
    }
}
