package com.goneworlds.core.bukkit.group.invitation.decline;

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
public class GroupInvitationDeclineMessage implements GroupMessage {
    private final String inviterName;
    private final String inviteeName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        if (player.getName().equalsIgnoreCase(this.inviteeName)) {
            return Component.text("You have declined the group invitation from", NamedTextColor.WHITE)
                    .appendSpace()
                    .append(Component.text(this.inviterName, NamedTextColor.RED));
        }
        return Component.text("Invitation request sent to", NamedTextColor.WHITE)
                .appendSpace()
                .append(Component.text(this.inviteeName, NamedTextColor.RED))
                .appendSpace()
                .append(Component.text("has been declined.", NamedTextColor.WHITE));
    }
}
