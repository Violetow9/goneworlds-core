package com.goneworlds.core.bukkit.menu;

import org.bukkit.inventory.InventoryView;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record MenuEntry(
        @NotNull UUID playerId,
        @NotNull Menu menu,
        @NotNull MenuContents contents,
        boolean isCloseable,
        @NotNull MenuCloseHandler closeHandler,
        @NotNull InventoryView inventoryView
) {
}
