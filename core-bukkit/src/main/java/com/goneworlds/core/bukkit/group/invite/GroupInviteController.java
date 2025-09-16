package com.goneworlds.core.bukkit.group.invite;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/16/25
 */

public interface GroupInviteController {
    boolean canInvite(@NotNull Player player, @NotNull String targetName);
}
