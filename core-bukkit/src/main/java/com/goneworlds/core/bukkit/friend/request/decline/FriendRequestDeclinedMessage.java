package com.goneworlds.core.bukkit.friend.request.decline;

import com.goneworlds.core.bukkit.friend.FriendMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 17/09/2025
 */

@RequiredArgsConstructor
public class FriendRequestDeclinedMessage implements FriendMessage {
    private final String inviterName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text("Friend request sent to", NamedTextColor.RED)
                .appendSpace()
                .append(Component.text(this.inviterName, NamedTextColor.RED))
                .appendSpace()
                .append(Component.text("has been declined.", NamedTextColor.RED));
    }
}
