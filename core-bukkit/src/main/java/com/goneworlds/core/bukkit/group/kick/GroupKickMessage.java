package com.goneworlds.core.bukkit.group.kick;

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
public class GroupKickMessage implements GroupMessage {
    private final String leaderName;
    private final String kickedMemberName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text(this.leaderName, NamedTextColor.RED)
                .appendSpace()
                .append(Component.text("has", NamedTextColor.WHITE))
                .appendSpace()
                .append(Component.text("kicked", NamedTextColor.RED))
                .appendSpace()
                .append(Component.text(this.kickedMemberName, NamedTextColor.RED))
                .appendSpace()
                .append(Component.text("from the group!", NamedTextColor.WHITE));
    }
}
