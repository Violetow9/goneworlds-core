package com.goneworlds.agora.queue;

import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 20/01/2025
 */

@Singleton
public class QueueMessageSender {
    private static final Component QUEUE_PREFIX = text("[Queue]", NamedTextColor.AQUA).appendSpace();

    public void sendMessage(@NotNull Player player, @NotNull Component message) {
        player.sendMessage(Component.newline().append(QUEUE_PREFIX.append(message))
                .append(Component.newline()));
    }

    public void sendMessage(@NotNull Player player, @NotNull QueueMessage message) {
        this.sendMessage(player, message.getMessage(player));
    }
}
