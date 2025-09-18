package com.goneworlds.core.bukkit.group.invitation.cancel;

import com.goneworlds.core.bukkit.group.GroupMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 19/09/2025
 */

@RequiredArgsConstructor
public class GroupInvitationCancelMessage implements GroupMessage {
    private final String inviterName;
    private final String inviteeName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        if (player.getName().equalsIgnoreCase(this.inviteeName)) {
            return Component.text("Invitation request received from", NamedTextColor.RED)
                    .appendSpace()
                    .append(Component.text(this.inviterName, NamedTextColor.YELLOW))
                    .appendSpace()
                    .append(Component.text("has been cancelled.", NamedTextColor.RED));
        }
        return Component.text("Invitation request sent to", NamedTextColor.RED)
                .appendSpace()
                .append(Component.text(this.inviteeName, NamedTextColor.YELLOW))
                .appendSpace()
                .append(Component.text("has been cancelled.", NamedTextColor.RED));
    }
}
