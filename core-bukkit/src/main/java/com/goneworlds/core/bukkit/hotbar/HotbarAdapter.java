package com.goneworlds.core.bukkit.hotbar;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 31/05/2024
 */

public interface HotbarAdapter {
    void execute(
            @NotNull Player player,
            @NotNull HotbarOptions options,
            @NotNull HashMapHotbarContents contents
    );
}
