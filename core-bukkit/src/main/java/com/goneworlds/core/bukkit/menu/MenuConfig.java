package com.goneworlds.core.bukkit.menu;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record MenuConfig(@NotNull Component title, int rows, @NotNull MenuCloseHandler closeHandler,
                         boolean isCloseable) {
}
