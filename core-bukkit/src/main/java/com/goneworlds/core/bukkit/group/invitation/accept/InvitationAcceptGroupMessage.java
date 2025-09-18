package com.goneworlds.core.bukkit.group.invitation.accept;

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
public class InvitationAcceptGroupMessage implements GroupMessage {
    private final String inviterName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text("You have accepted the group invitation from", NamedTextColor.WHITE)
                .appendSpace()
                .append(Component.text(this.inviterName, NamedTextColor.GREEN));
    }
}
