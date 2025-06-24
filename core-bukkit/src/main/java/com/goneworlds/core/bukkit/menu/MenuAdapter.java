package com.goneworlds.core.bukkit.menu;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public interface MenuAdapter {
    default int getRows() {
        return 6;
    }

    @NotNull Component getTitle(@NotNull Player player);

    void onOpen(@NotNull Player player, @NotNull Menu menu);

    default void onClose(@NotNull Player player) {
    }

    default boolean isCloseable() {
        return true;
    }
}
