package com.goneworlds.core.bukkit.api.menu;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

/**
 * Created by Violetow9 on 9/8/25
 */

public record CompositeMenuOpenHandler(@NotNull Collection<MenuOpenHandler> openHandlers)
        implements MenuOpenHandler {

    @Override
    public void handleOpen(@NotNull Player player, @NotNull Menu menu) {
        for (MenuOpenHandler handler : this.openHandlers) {
            handler.handleOpen(player, menu);
        }
    }
}
