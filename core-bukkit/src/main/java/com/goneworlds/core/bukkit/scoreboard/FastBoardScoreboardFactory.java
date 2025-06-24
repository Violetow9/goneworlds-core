package com.goneworlds.core.bukkit.scoreboard;

import fr.mrmicky.fastboard.adventure.FastBoard;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 24/07/2024
 */

public class FastBoardScoreboardFactory implements ScoreboardFactory {

    @Override
    public @NotNull Scoreboard create(@NotNull Player player) {
        return new FastBoardAdapter(new FastBoard(player));
    }
}
