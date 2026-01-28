package com.goneworlds.core.bukkit.group;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public interface GroupCommandExecutor {
    boolean execute(@NotNull Player sender, @NotNull String[] arguments);
}
