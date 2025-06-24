package com.goneworlds.core.bukkit.menu;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 4/22/24
 */

public class BukkitInventoryFactory {
    private final Plugin plugin;

    @Inject
    public BukkitInventoryFactory(Plugin plugin) {
        this.plugin = plugin;
    }

    public @NotNull Inventory createInventory(@NotNull InventoryType type, @NotNull Component title) {
        Preconditions.checkNotNull(type, "Type cannot be null");
        Preconditions.checkNotNull(title, "Title cannot be null");
        return this.plugin.getServer().createInventory(null, type, title);
    }

    public @NotNull Inventory createChestInventory(int size, @NotNull Component title) {
        Preconditions.checkArgument(size > 0, "Size must be greater than 0");
        Preconditions.checkNotNull(title, "Title cannot be null");
        return this.plugin.getServer().createInventory(null, size, title);
    }
}
