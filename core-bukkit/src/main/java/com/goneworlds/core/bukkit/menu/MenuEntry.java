package com.goneworlds.core.bukkit.menu;

import com.goneworlds.core.bukkit.api.menu.Menu;
import com.goneworlds.core.bukkit.api.menu.MenuAdapter;
import org.bukkit.inventory.InventoryView;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/25/25
 */

public record MenuEntry(
        @NotNull Menu menu,
        @NotNull MenuAdapter adapter,
        @NotNull MenuInventory inventory,
        @NotNull MenuContents contents,
        @NotNull InventoryView inventoryView
) {
}
