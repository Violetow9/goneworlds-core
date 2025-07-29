package com.goneworlds.core.bukkit.hotbar;

import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * Created by Violetow9 on 7/29/25
 */

public interface HotbarContents extends Iterable<HotbarButton> {
    void set(int slot, @NotNull HotbarButton button);

    void set(int slot, @NotNull Consumer<HotbarButtonBuilder> buttonBuilderConsumer);

    void remove(int slot);

    @NotNull Optional<HotbarButton> get(int slot);

    boolean exists(int slot);

    void clear();

    @NotNull Map<Integer, HotbarButton> asMap();
}
