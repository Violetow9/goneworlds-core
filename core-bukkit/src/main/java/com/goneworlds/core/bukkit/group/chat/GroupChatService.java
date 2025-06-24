package com.goneworlds.core.bukkit.group.chat;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public interface GroupChatService {
    void playerChat(@NotNull Player sender, @NotNull String message);

    void groupMemberChat(@NotNull Player player, @NotNull String memberName, @NotNull String message);
}
