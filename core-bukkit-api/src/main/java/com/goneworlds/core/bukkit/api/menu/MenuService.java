package com.goneworlds.core.bukkit.api.menu;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Created by Violetow9 on 9/25/25
 */

public interface MenuService {
    @NotNull Menu openMenu(@NotNull Player player, @NotNull MenuAdapter menuAdapter);

    void closeMenu(@NotNull Player player);

    @NotNull Optional<Menu> getMenu(@NotNull Player player);
}
