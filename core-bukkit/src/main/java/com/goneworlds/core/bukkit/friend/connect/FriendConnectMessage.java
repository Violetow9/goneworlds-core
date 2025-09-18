package com.goneworlds.core.bukkit.friend.connect;

import com.goneworlds.core.bukkit.friend.FriendMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/09/2025
 */

@RequiredArgsConstructor
public class FriendConnectMessage implements FriendMessage {
    private final String friendName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text(this.friendName, NamedTextColor.YELLOW)
                .appendSpace()
                .append(Component.text("is now online!", NamedTextColor.GREEN));
    }
}
