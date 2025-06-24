package com.goneworlds.core.bukkit.scoreboard;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 10/01/2025
 */

public interface ScoreboardAdapter {
    void onAssign(@NotNull Player player, @NotNull Scoreboard scoreboard);
}
