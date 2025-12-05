package com.goneworlds.agora.heroselection.clear;

import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuOpenHandler;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/28/25
 */

@Singleton
public class ClearMenuAdapter implements MenuOpenHandler {
    private final MenuButton menuButton;

    @Inject
    public ClearMenuAdapter(@ClearBinding MenuButton menuButton) {
        this.menuButton = menuButton;
    }

    @Override
    public void handleOpen(@NotNull Player player, @NotNull Menu menu) {
        menu.set(5, 6, this.menuButton);
    }
}
