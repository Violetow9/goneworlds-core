package com.goneworlds.core.bukkit.friend;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class CantDoThatFriendMessage implements FriendMessage {
    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text("You cannot do that.", NamedTextColor.RED);
    }
}
