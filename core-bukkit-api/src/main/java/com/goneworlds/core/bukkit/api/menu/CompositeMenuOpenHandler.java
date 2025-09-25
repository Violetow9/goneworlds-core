package com.goneworlds.core.bukkit.api.menu;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 9/8/25
 */

public record CompositeMenuOpenHandler(@NotNull List<MenuOpenHandler> openHandlers)
        implements MenuOpenHandler {
    @Override
    public void handleOpen(@NotNull Player player, @NotNull MenuButtons menuButtons) {
        for (MenuOpenHandler handler : openHandlers) {
            handler.handleOpen(player, menuButtons);
        }
    }
}
