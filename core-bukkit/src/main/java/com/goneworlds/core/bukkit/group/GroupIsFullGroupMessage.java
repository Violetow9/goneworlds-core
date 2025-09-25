package com.goneworlds.core.bukkit.group;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/09/2025
 */

public class GroupIsFullGroupMessage implements GroupMessage {
    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text("Group is already full", NamedTextColor.RED);
    }
}
