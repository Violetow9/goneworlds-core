package com.goneworlds.core.bukkit.group.join;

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
public class GroupJoinMessage implements GroupMessage {
    private final String memberName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        if (this.memberName.equalsIgnoreCase(player.getName())) {
            return Component.text("You have joined the group.", NamedTextColor.GREEN);
        }
        return Component.text(this.memberName, NamedTextColor.GREEN)
                .appendSpace()
                .append(Component.text("joined", NamedTextColor.GREEN))
                .appendSpace()
                .append(Component.text("the group.", NamedTextColor.WHITE));
    }
}
