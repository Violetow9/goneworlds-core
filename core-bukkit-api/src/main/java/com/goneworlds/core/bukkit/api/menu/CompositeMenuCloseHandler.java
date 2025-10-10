package com.goneworlds.core.bukkit.api.menu;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

/**
 * Created by Violetow9 on 9/8/25
 */

public record CompositeMenuCloseHandler(@NotNull Collection<MenuCloseHandler> closeHandlers)
        implements MenuCloseHandler {

    @Override
    public void onClose(@NotNull Player player) {
        for (MenuCloseHandler closeHandler : this.closeHandlers) {
            closeHandler.onClose(player);
        }
    }
}
