package com.goneworlds.core.bukkit.hotbar;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Created by Violetow9 on 17/12/2024
 */

@RequiredArgsConstructor
public class HotbarContents {
    private final HotbarInventory inventory;
    private final Map<Integer, HotbarButton> buttons = new HashMap<>();

    public void set(int slot, @NotNull HotbarButton button) {
        this.buttons.put(slot, button);
        this.inventory.set(slot, button.itemSupplier().get());
    }

    public void remove(int slot) {
        this.buttons.remove(slot);
        this.inventory.remove(slot);
    }

    public @NotNull Optional<HotbarButton> get(int slot) {
        return Optional.ofNullable(this.buttons.get(slot));
    }

    public boolean exists(int slot) {
        return this.buttons.containsKey(slot);
    }

    public void clear() {
        this.buttons.clear();
        this.inventory.clear();
    }
}
