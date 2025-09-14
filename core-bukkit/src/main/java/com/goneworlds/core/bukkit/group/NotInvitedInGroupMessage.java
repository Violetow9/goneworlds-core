package com.goneworlds.core.bukkit.group;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/09/2025
 */

public class NotInvitedInGroupMessage implements GroupMessage {
    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text("You have not been invited to a group", NamedTextColor.RED);
    }
}
