package com.goneworlds.core.bukkit.group.kick;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/01/2025
 */

public interface GroupKickService {
    void playerKickMember(@NotNull Player player, @NotNull String targetName);

    void leaderKickMember(@NotNull Player player, @NotNull String leaderName, @NotNull String memberName);
}
