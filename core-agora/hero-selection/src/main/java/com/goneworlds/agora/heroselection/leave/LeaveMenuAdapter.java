package com.goneworlds.agora.heroselection.leave;

import com.goneworlds.core.bukkit.api.menu.MenuButton;
import com.goneworlds.core.bukkit.api.menu.MenuButtons;
import com.goneworlds.core.bukkit.api.menu.MenuOpenHandler;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/26/25
 */

public class LeaveMenuAdapter implements MenuOpenHandler {
    private final MenuButton leaveButton;

    @Inject
    public LeaveMenuAdapter(@LeaveBinding MenuButton leaveButton) {
        this.leaveButton = leaveButton;
    }

    @Override
    public void handleOpen(@NotNull Player player, @NotNull MenuButtons buttons) {
        buttons.set(5, 2, this.leaveButton);
    }
}
