package com.goneworlds.core.bukkit.friend.request.receive;

import com.goneworlds.core.bukkit.friend.FriendMessage;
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
 * Created by Violetow9 on 17/09/2025
 */

@RequiredArgsConstructor
public class FriendRequestReceiveMessage implements FriendMessage {
    private final String inviterName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        TextComponent accept = text("[Accept]", NamedTextColor.GREEN)
                .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.RUN_COMMAND, "/friend request accept " + this.inviterName))
                .hoverEvent(HoverEvent.hoverEvent(HoverEvent.Action.SHOW_TEXT, text("Accept", NamedTextColor.GREEN)
                        .appendSpace()
                        .append(text(this.inviterName, NamedTextColor.GRAY))
                        .appendSpace()
                        .append(text("'s friend request!", NamedTextColor.GREEN))
                ));

        TextComponent decline = text("[Decline]", NamedTextColor.RED)
                .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.RUN_COMMAND, "/friend request decline " + this.inviterName))
                .hoverEvent(HoverEvent.hoverEvent(HoverEvent.Action.SHOW_TEXT, text("Decline", NamedTextColor.RED)
                        .appendSpace()
                        .append(text(this.inviterName, NamedTextColor.GRAY))
                        .appendSpace()
                        .append(text("'s friend request!", NamedTextColor.RED))
                ));

        return Component.text("Friend request received from", NamedTextColor.GREEN)
                .appendSpace()
                .append(text(this.inviterName, NamedTextColor.GREEN))
                .appendSpace()
                .append(text("Do you want to accept?", NamedTextColor.WHITE))
                .appendSpace()
                .append(accept)
                .appendSpace()
                .append(decline);
    }
}
