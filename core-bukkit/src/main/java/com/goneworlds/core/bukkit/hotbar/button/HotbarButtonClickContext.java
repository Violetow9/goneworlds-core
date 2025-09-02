package com.goneworlds.core.bukkit.hotbar.button;

import org.bukkit.entity.Player;
import org.bukkit.event.block.Action;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record HotbarButtonClickContext(@NotNull Player player, @NotNull Action action) {
}
