package com.goneworlds.core.bukkit.group.invitation.expire;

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
public class GroupInvitationExpireMessage implements GroupMessage {
    private final String inviterName;
    private final String inviteeName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        if (player.getName().equalsIgnoreCase(this.inviteeName)) {
            return Component.text("Invitation request received from", NamedTextColor.WHITE)
                    .appendSpace()
                    .append(Component.text(this.inviterName, NamedTextColor.RED))
                    .appendSpace()
                    .append(Component.text("has", NamedTextColor.WHITE))
                    .appendSpace()
                    .append(Component.text("expired", NamedTextColor.RED));
        }

        return Component.text("Invitation", NamedTextColor.WHITE)
                .appendSpace()
                .append(Component.text("request", NamedTextColor.RED))
                .appendSpace()
                .append(Component.text("sent to", NamedTextColor.WHITE))
                .appendSpace()
                .append(Component.text(this.inviteeName, NamedTextColor.RED))
                .appendSpace()
                .append(Component.text("has", NamedTextColor.WHITE))
                .appendSpace()
                .append(Component.text("expired", NamedTextColor.RED));
    }
}
