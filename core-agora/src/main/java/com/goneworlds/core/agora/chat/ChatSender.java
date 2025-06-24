package com.goneworlds.core.agora.chat;

import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class ChatSender {
    private final Plugin plugin;
    private final ChatFormatter chatFormatter;

    @Inject
    public ChatSender(Plugin plugin, ChatFormatter chatFormatter) {
        this.plugin = plugin;
        this.chatFormatter = chatFormatter;
    }

    public void sendChat(@NotNull Chat chat) {
        Component formattedMessage = this.chatFormatter.formatMessage(chat);
        this.plugin.getServer().broadcast(formattedMessage);
    }
}
