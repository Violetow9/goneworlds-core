package com.goneworlds.core.bukkit.chat;

import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 11/4/25
 */

public class ChatBroadcaster {
    private final Plugin plugin;
    private final ChatFormatter chatFormatter;

    @Inject
    public ChatBroadcaster(
            Plugin plugin,
            ChatFormatter chatFormatter
    ) {
        this.plugin = plugin;
        this.chatFormatter = chatFormatter;
    }

    public void broadcastChat(@NotNull Chat chat) {
        Component formattedMessage = this.chatFormatter.formatMessage(chat);
        this.plugin.getServer().broadcast(formattedMessage);
    }
}
