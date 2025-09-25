package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.GroupMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/09/2025
 */

@RequiredArgsConstructor
public class TargetAlreadyInvitedGroupMessage implements GroupMessage {
    private final String targetName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text("A group invitation has already been sent to", NamedTextColor.RED)
                .appendSpace()
                .append(Component.text(this.targetName, NamedTextColor.GRAY));
    }
}
