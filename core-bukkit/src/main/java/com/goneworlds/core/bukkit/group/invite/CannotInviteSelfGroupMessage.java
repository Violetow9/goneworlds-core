package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.GroupMessage;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/09/2025
 */

public class CannotInviteSelfGroupMessage implements GroupMessage {

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text("You cannot invite yourself to the group!", NamedTextColor.RED);
    }
}
