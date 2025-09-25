package com.goneworlds.core.bukkit.api.menu;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record MenuButtonClickContext(
        @NotNull Player player,
        @NotNull MenuButtonClick click
) {
}
