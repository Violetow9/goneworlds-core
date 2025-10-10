package com.goneworlds.agora.heroselection.waiting;

import com.goneworlds.core.bukkit.api.menu.Menu;
import com.goneworlds.core.bukkit.api.menu.MenuButton;
import com.goneworlds.core.bukkit.api.menu.MenuOpenHandler;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 10/10/25
 */

public class WaitingMenuAdapter implements MenuOpenHandler {
    private final MenuButton menuButton;

    @Inject
    public WaitingMenuAdapter(@WaitingBinding MenuButton menuButton) {
        this.menuButton = menuButton;
    }

    @Override
    public void handleOpen(@NotNull Player player, @NotNull Menu menu) {
        menu.set(5, 4, this.menuButton);
    }
}
