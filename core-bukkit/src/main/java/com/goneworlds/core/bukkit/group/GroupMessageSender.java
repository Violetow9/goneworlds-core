package com.goneworlds.core.bukkit.group;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupMessageSender {
    private static final Component GROUP_PREFIX = Component.text("[Group]", NamedTextColor.GOLD);

    public void sendGroupMessage(@NotNull Player player, @NotNull Component message) {
        player.sendMessage(Component.newline()
                .append(GROUP_PREFIX)
                .appendSpace()
                .append(message)
                .appendNewline()
        );
    }

    public void sendGroupMessage(@NotNull Player player, @NotNull GroupMessage message) {
        sendGroupMessage(player, message.getMessage(player));
    }
}
