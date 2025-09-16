package com.goneworlds.core.bukkit.group.invite;

import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 9/16/25
 */

@RequiredArgsConstructor
public class CompositeGroupInviteController implements GroupInviteController {
    private final List<GroupInviteController> controllers;

    @Override
    public boolean canInvite(@NotNull Player player, @NotNull String targetName) {
        for (GroupInviteController controller : controllers) {
            if (!controller.canInvite(player, targetName)) {
                return false;
            }
        }
        return true;
    }
}
