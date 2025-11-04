package com.goneworlds.core.agora.chat;

import com.goneworlds.core.bukkit.chat.Chat;
import com.goneworlds.core.bukkit.chat.ChatFormatter;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 11/4/25
 */

public class AgoraChatFormatter implements ChatFormatter {

    @Override
    public @NotNull Component formatMessage(@NotNull Chat chat) {
        return text(chat.profile().name().displayName(), NamedTextColor.GREEN)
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
    }
}
