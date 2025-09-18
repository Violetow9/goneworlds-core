package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.GroupMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 14/09/2025
 */

@RequiredArgsConstructor
public class MemberInviteGroupMessage implements GroupMessage {
    private final String inviterName;
    private final String inviteeName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text(this.inviterName, NamedTextColor.GREEN)
                .appendSpace()
                .append(Component.text("has", NamedTextColor.WHITE))
                .appendSpace()
                .append(Component.text("invited", NamedTextColor.GREEN))
                .appendSpace()
                .append(Component.text(this.inviteeName, NamedTextColor.GREEN))
                .appendSpace()
                .append(Component.text("to join the group", NamedTextColor.WHITE));
    }
}
