package com.goneworlds.core.agora.chat;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/3/24
 */

public class ChatFormatter {
    public @NotNull Component formatMessage(@NotNull Chat chat) {
        return Component.text(chat.playerName(), NamedTextColor.GREEN)
                .hoverEvent(Component.text("Cliquer pour envoyer un message privé", NamedTextColor.GRAY))
                .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/msg " + chat.playerName() + " "))
                .append(Component.text(":", NamedTextColor.WHITE))
                .append(Component.space())
                .append(Component.text(chat.message(), NamedTextColor.WHITE));
    }
}
