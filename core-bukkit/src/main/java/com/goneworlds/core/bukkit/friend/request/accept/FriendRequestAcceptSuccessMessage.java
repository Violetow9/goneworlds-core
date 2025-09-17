package com.goneworlds.core.bukkit.friend.request.accept;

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
public class FriendRequestAcceptSuccessMessage implements FriendMessage {
    private final String targetName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text("Successfully accepted friend request from", NamedTextColor.GREEN)
                .appendSpace()
                .append(Component.text(this.targetName, NamedTextColor.YELLOW));
    }
}
