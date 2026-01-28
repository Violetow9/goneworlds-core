package com.goneworlds.core.bukkit.scoreboard;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 24/07/2024
 */

public interface ScoreboardFactory {
    @NotNull
    Scoreboard create(@NotNull Player player);
}
