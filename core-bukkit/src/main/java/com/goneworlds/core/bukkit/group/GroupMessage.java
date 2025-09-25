package com.goneworlds.core.bukkit.group;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 11/09/2025
 */

public interface GroupMessage {
    @NotNull Component getMessage(@NotNull Player player);
}
