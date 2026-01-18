package com.goneworlds.core.bukkit.friend.remove;

import com.goneworlds.core.bukkit.friend.FriendMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 17/09/2025
 */

@RequiredArgsConstructor
public class FriendRemovedMessage implements FriendMessage {
    private final String removerName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return text("You have been removed from", NamedTextColor.RED)
                .appendSpace()
                .append(text(this.removerName, NamedTextColor.YELLOW))
                .appendSpace()
                .append(text("friends list.", NamedTextColor.RED));
    }
}
