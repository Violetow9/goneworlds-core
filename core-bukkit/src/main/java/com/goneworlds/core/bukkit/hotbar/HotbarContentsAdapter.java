package com.goneworlds.core.bukkit.hotbar;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 7/29/25
 */

public interface HotbarContentsAdapter {
    void giveHotbar(@NotNull Player player, @NotNull HotbarContents contents);
}
