package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.bukkit.group.GroupMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/09/2025
 */

@RequiredArgsConstructor
public class GroupMemberChattedMessage implements GroupMessage {
    private final String senderName;
    private final String message;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text(this.senderName, NamedTextColor.GREEN)
                .append(Component.text(":", NamedTextColor.WHITE))
                .appendSpace()
                .append(Component.text(message, NamedTextColor.WHITE));
    }
}
