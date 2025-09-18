package com.goneworlds.core.bukkit.friend;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 14/09/2025
 */

public interface FriendMessage {
    @NotNull Component getMessage(@NotNull Player player);
}
