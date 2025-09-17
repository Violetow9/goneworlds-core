package com.goneworlds.core.bukkit.friend.remove;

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
public class SuccessFriendRemoveMessage implements FriendMessage {
    private final String targetName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text("Successfully removed", NamedTextColor.RED)
                .appendSpace()
                .append(Component.text(this.targetName, NamedTextColor.YELLOW))
                .appendSpace()
                .append(Component.text("from your friends list.", NamedTextColor.RED));
    }
}
