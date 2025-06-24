package com.goneworlds.core.bukkit.group.leave;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public interface GroupLeaveService {
    void leave(@NotNull Player sender);

    void groupMemberLeave(@NotNull Player receiver, @NotNull String groupMemberName);
}
