package com.goneworlds.core.bukkit.hotbar;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/16/24
 */

public interface Hotbar {
    void add(@NotNull HotbarButton button);

    void add(@NotNull HotbarButtonAdapter buttonAdapter);

    void set(int slot, @NotNull HotbarButton button);

    void set(int slot, @NotNull HotbarButtonAdapter buttonAdapter);

    void remove(int slot);

    void clear();
}
