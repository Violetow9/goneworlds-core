package com.goneworlds.core.bukkit.friend;

import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

@Singleton
public class FriendMessageSender {
    private static final Component FRIEND_PREFIX = Component.text("[Friend]", NamedTextColor.GREEN);

    public void sendFriendMessage(@NotNull Player player, @NotNull Component message) {
        player.sendMessage(Component.newline()
                .append(FRIEND_PREFIX)
                .appendSpace()
                .append(message)
                .appendNewline()
        );
    }

    public void sendFriendMessage(@NotNull Player player, @NotNull FriendMessage message) {
        sendFriendMessage(player, message.getMessage(player));
    }
}
