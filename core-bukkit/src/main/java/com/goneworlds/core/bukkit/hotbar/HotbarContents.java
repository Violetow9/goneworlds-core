package com.goneworlds.core.bukkit.hotbar;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.function.Consumer;

/**
 * Created by Violetow9 on 17/12/2024
 */

public interface HotbarContents {
    void set(int slot, @NotNull Consumer<HotbarButtonClickContext> clickConsumer);

    void remove(int slot);

    @NotNull Optional<Consumer<HotbarButtonClickContext>> get(int slot);

    boolean exists(int slot);

    void clear();
}
