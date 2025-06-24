package com.goneworlds.core.bukkit.scoreboard;

import com.google.common.base.Preconditions;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

/**
 * Created by Violetow9 on 24/07/2024
 */

@RequiredArgsConstructor
public class ValidatingScoreboard implements Scoreboard {
    private final Scoreboard scoreboard;

    @Override
    public void delete() {
        this.scoreboard.delete();
    }

    @Override
    public void title(@NotNull Component title) {
        Preconditions.checkNotNull(title);
        this.scoreboard.title(title);
    }

    @Override
    public void lines(@NotNull Collection<Component> lines) {
        Preconditions.checkNotNull(lines);
        this.scoreboard.lines(lines);
    }

    @Override
    public void lines(@NotNull Component... lines) {
        Preconditions.checkNotNull(lines);
        this.scoreboard.lines(lines);
    }

    @Override
    public void line(int index, @NotNull Component line) {
        Preconditions.checkNotNull(line);
        Preconditions.checkArgument(index >= 0);
        this.scoreboard.line(index, line);
    }

    @Override
    public void clear() {
        this.scoreboard.clear();
    }
}
