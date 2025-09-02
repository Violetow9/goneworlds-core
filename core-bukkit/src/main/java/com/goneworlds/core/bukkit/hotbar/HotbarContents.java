package com.goneworlds.core.bukkit.hotbar;

import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;

/**
 * Created by Violetow9 on 7/29/25
 */

public interface HotbarContents extends Iterable<HotbarButtonAdapter> {
    void set(int slot, @NotNull HotbarButtonAdapter buttonAdapter);

    void remove(int slot);

    @NotNull Optional<HotbarButtonAdapter> get(int slot);

    boolean exists(int slot);

    void clear();

    @NotNull Map<Integer, HotbarButtonAdapter> asMap();
}
