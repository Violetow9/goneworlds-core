package com.goneworlds.core.bukkit.api.menu;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/8/25
 */

public interface MenuTitleProvider {
    @NotNull Component getTitle(@NotNull Player player);
}
