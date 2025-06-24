package com.goneworlds.core.bukkit.scoreboard;

import fr.mrmicky.fastboard.adventure.FastBoard;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

/**
 * Created by Violetow9 on 24/07/2024
 */

@RequiredArgsConstructor
public class FastBoardAdapter implements Scoreboard {
    private final FastBoard fastBoard;

    @Override
    public void delete() {
        this.fastBoard.delete();
    }

    @Override
    public void title(@NotNull Component title) {
        this.fastBoard.updateTitle(title);
    }

    @Override
    public void lines(@NotNull Collection<Component> lines) {
        this.fastBoard.updateLines(lines);
    }

    @Override
    public void lines(@NotNull Component... lines) {
        this.fastBoard.updateLines(lines);
    }

    @Override
    public void line(int index, @NotNull Component line) {
        this.fastBoard.updateLine(index, line);
    }

    @Override
    public void clear() {
        int lineAmount = this.fastBoard.getLines().size();
        for (int i = 0; i < lineAmount; i++) {
            this.fastBoard.removeLine(0);
        }
    }
}
