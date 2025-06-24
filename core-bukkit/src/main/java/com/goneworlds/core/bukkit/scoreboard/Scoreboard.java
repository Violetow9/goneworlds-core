package com.goneworlds.core.bukkit.scoreboard;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

/**
 * Created by Violetow9 on 24/07/2024
 */

public interface Scoreboard {
    void delete();
    
    void title(@NotNull Component title);

    void lines(@NotNull Collection<Component> lines);

    void lines(@NotNull Component... lines);

    void line(int index, @NotNull Component line);

    void clear();
}
