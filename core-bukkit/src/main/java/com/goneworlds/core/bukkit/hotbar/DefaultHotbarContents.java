package com.goneworlds.core.bukkit.hotbar;

import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class DefaultHotbarContents implements HotbarContents {
    private final Map<Integer, Consumer<HotbarButtonClickContext>> buttons = new HashMap<>();

    @Override
    public void set(int slot, @NotNull Consumer<HotbarButtonClickContext> clickConsumer) {
        this.buttons.put(slot, clickConsumer);
    }

    @Override
    public void remove(int slot) {
        this.buttons.remove(slot);
    }

    @Override
    public @NotNull Optional<Consumer<HotbarButtonClickContext>> get(int slot) {
        return Optional.ofNullable(this.buttons.get(slot));
    }

    @Override
    public boolean exists(int slot) {
        return this.buttons.containsKey(slot);
    }

    @Override
    public void clear() {
        this.buttons.clear();
    }
}
