package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.core.bukkit.friend.Friend;
import com.goneworlds.core.bukkit.friend.FriendMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Created by Violetow9 on 14/09/2025
 */

@RequiredArgsConstructor
public class FriendListMessage implements FriendMessage {
    private final FriendList friendList;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        TextComponent message = Component.text("Your Friends:", NamedTextColor.GREEN).appendNewline();

        if (this.friendList.isEmpty()) {
            message = message.append(Component.text("You have no friends added.", NamedTextColor.YELLOW));
        } else {
            ZoneId zone = ZoneId.systemDefault();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

            for (Friend friend : this.friendList) {
                ZonedDateTime dateTime = friend.since().atZone(zone);
                String formattedSince = dateTime.format(formatter);

                message = message.append(Component.text("-", NamedTextColor.WHITE))
                        .appendSpace()
                        .append(Component.text(friend.name(), friend.online() ? NamedTextColor.GREEN : NamedTextColor.RED))
                        .appendSpace()
                        .append(Component.text("since", NamedTextColor.WHITE))
                        .appendSpace()
                        .append(Component.text(formattedSince, NamedTextColor.YELLOW))
                        .appendNewline();
            }
            message = message.append(Component.text("Total Friends: " + this.friendList.size(), NamedTextColor.YELLOW));
        }

        return message;
    }
}
