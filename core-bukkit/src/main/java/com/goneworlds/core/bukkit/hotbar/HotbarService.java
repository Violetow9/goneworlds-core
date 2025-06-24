package com.goneworlds.core.bukkit.hotbar;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 30/05/2024
 */

public interface HotbarService {
    @NotNull Hotbar createHotbar(@NotNull Player player);

    void openHotbar(@NotNull Player player, @NotNull HotbarAdapter hotbarAdapter);

    void removeHotbar(@NotNull Player player);
}
