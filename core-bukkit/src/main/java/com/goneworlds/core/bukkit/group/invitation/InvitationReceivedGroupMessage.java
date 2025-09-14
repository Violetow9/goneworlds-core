package com.goneworlds.core.bukkit.group.invitation;

import com.goneworlds.core.bukkit.group.GroupMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 14/09/2025
 */

@RequiredArgsConstructor
public class InvitationReceivedGroupMessage implements GroupMessage {
    private final String senderName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        TextComponent accept = text("[Accept]", NamedTextColor.GREEN)
                .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.RUN_COMMAND, "/group invitation accept " + this.senderName))
                .hoverEvent(HoverEvent.hoverEvent(HoverEvent.Action.SHOW_TEXT, text("Accept", NamedTextColor.GREEN)
                        .appendSpace()
                        .append(text(this.senderName, NamedTextColor.GRAY))
                        .appendSpace()
                        .append(text("'s group invitation!", NamedTextColor.GREEN))
                ));

        TextComponent decline = text("[Decline]", NamedTextColor.RED)
                .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.RUN_COMMAND, "/group invitation decline " + this.senderName))
                .hoverEvent(HoverEvent.hoverEvent(HoverEvent.Action.SHOW_TEXT, text("Decline", NamedTextColor.RED)
                        .appendSpace()
                        .append(text(this.senderName, NamedTextColor.GRAY))
                        .appendSpace()
                        .append(text("'s group invitation", NamedTextColor.RED))
                ));

        return Component.text("Invitation", NamedTextColor.WHITE)
                .appendSpace()
                .append(text("request received", NamedTextColor.GREEN))
                .appendSpace()
                .append(text("from", NamedTextColor.WHITE))
                .appendSpace()
                .append(text(this.senderName, NamedTextColor.GREEN))
                .appendSpace()
                .append(text("Do you want to join?", NamedTextColor.WHITE))
                .appendSpace()
                .append(accept)
                .appendSpace()
                .append(decline);
    }
}
