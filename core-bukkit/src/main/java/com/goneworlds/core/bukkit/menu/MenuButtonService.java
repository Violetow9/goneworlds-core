package com.goneworlds.core.bukkit.menu;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 5/22/24
 */

public interface MenuButtonService {
    boolean handleClick(@NotNull Player player, @NotNull MenuButtonClick click);
}
