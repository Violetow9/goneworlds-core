package com.goneworlds.agora.chat;

import com.goneworlds.core.bukkit.chat.Chat;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 11/4/25
 */

@Singleton
public class AgoraChatEventListener implements Listener {
    private final Plugin plugin;

    @Inject
    public AgoraChatEventListener(Plugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onChat(AgoraChatEvent event) {
        Chat chat = event.getChat();
        Component formattedMessage = text(chat.profile().name().displayName(), NamedTextColor.GREEN)
                .hoverEvent(text("Cliquer pour envoyer un message privé", NamedTextColor.GRAY))
                .clickEvent(ClickEvent.clickEvent(
                        ClickEvent.Action.SUGGEST_COMMAND,
                        ClickEvent.Payload.string(
                                String.format("/msg %s ", chat.profile().name().displayName())
                        ))
                )
                .append(text(":", NamedTextColor.WHITE))
                .appendSpace()
                .append(text(chat.message(), NamedTextColor.WHITE));
        this.plugin.getServer().broadcast(formattedMessage);
    }
}
