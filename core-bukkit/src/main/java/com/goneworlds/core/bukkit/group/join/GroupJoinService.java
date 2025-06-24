package com.goneworlds.core.bukkit.group.join;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public interface GroupJoinService {
    void join(@NotNull Player player, @NotNull String groupMemberName);
}
