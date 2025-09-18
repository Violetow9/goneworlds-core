package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.bukkit.group.GroupMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 17/09/2025
 */

@RequiredArgsConstructor
public class SuccessGroupKickMessage implements GroupMessage {
    private final String targetName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text("You have kicked", NamedTextColor.WHITE)
                .appendSpace()
                .append(Component.text(this.targetName, NamedTextColor.RED))
                .appendSpace()
                .append(Component.text("from the group.", NamedTextColor.WHITE));
    }
}
