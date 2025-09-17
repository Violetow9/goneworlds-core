package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.bukkit.group.GroupMessage;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class SuccessGroupLeaveMessage implements GroupMessage {
    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text("You have left the group.", NamedTextColor.RED);
    }
}
