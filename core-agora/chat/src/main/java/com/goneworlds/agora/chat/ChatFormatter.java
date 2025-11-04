package com.goneworlds.agora.chat;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 12/3/24
 */

public class ChatFormatter {

    public @NotNull Component formatMessage(@NotNull Chat chat) {
        return text(chat.playerName(), NamedTextColor.GREEN)
                .hoverEvent(text("Cliquer pour envoyer un message privé", NamedTextColor.GRAY))
                .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.SUGGEST_COMMAND, ClickEvent.Payload.string("/msg " + chat.playerName() + " ")))
                .append(text(":", NamedTextColor.WHITE))
                .appendSpace()
                .append(text(chat.message(), NamedTextColor.WHITE));
    }
}
