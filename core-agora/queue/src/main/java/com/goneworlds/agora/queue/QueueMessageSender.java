package com.goneworlds.agora.queue;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 20/01/2025
 */

public class QueueMessageSender {
    private static final Component QUEUE_PREFIX = Component.text("[Queue]", NamedTextColor.AQUA)
            .append(Component.space());

    public void sendMessage(@NotNull Player player, @NotNull Component message) {
        player.sendMessage(Component.newline().append(QUEUE_PREFIX.append(message))
                .append(Component.newline()));
    }

    public void sendMessage(@NotNull Player player, @NotNull QueueMessage message) {
        this.sendMessage(player, message.getMessage(player));
    }
}
