package com.goneworlds.core.agora.heroselection.leave;

import com.goneworlds.core.bukkit.menu.MenuCloseHandler;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 10/10/25
 */

public class LeaveMenuCloseHandler implements MenuCloseHandler {
    private final LeaveService leaveService;

    @Inject
    public LeaveMenuCloseHandler(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @Override
    public void onClose(@NotNull Player player) {
        this.leaveService.leaveHeroSelection(player);
    }
}
