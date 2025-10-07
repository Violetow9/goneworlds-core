package com.goneworlds.agora.heroselection.clear;

import com.goneworlds.core.bukkit.api.menu.Menu;
import com.goneworlds.core.bukkit.api.menu.MenuButton;
import com.goneworlds.core.bukkit.api.menu.MenuOpenHandler;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/28/25
 */

public class ClearMenuAdapter implements MenuOpenHandler {
    private final ClearService clearService;

    @Inject
    public ClearMenuAdapter(ClearService clearService) {
        this.clearService = clearService;
    }

    @Override
    public void handleOpen(@NotNull Player player, @NotNull Menu menu) {
        menu.set(
                5,
                6,
                MenuButton.ofAdapter(new ClearButtonAdapter(this.clearService))
        );
    }
}
