package com.goneworlds.core.bukkit.menu;

import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.MenuType;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 09/09/2025
 */

public interface MenuTypeOptions {
    static @NotNull MenuTypeOptions of(@NotNull InventoryType type) {
        return new MenuTypeOptions() {
            @Override
            public @NotNull InventoryType getType() {
                return type;
            }

            @Override
            public int getRows() {
                return type.getMenuType()
                return type.getDefaultSize() / 9;
            }
        };
    }

    @NotNull MenuType getType();

    int getRows();
}
