package com.goneworlds.core.agora.heroselection.leave;

import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuOpenHandler;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/26/25
 */

public class LeaveMenuOpenHandler implements MenuOpenHandler {
    private final MenuButton leaveButton;

    @Inject
    public LeaveMenuOpenHandler(@LeaveBinding MenuButton leaveButton) {
        this.leaveButton = leaveButton;
    }

    @Override
    public void handleOpen(@NotNull Player player, @NotNull Menu menu) {
        menu.set(5, 2, this.leaveButton);
    }
}
