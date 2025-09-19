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
    private final String memberName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        if (player.getName().equalsIgnoreCase(this.memberName)) {
            return Component.text("You have been kicked from the group", NamedTextColor.RED);
        }
        
        return Component.text(this.memberName, NamedTextColor.RED)
                .appendSpace()
                .append(Component.text("has been kicked from the group", NamedTextColor.RED));
    }
}
