package com.goneworlds.core.bukkit.menu;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Created by Violetow9 on 08/01/2025
 */

@RequiredArgsConstructor
public class HashMapMenuContents implements MenuContents {
    private final int size;
    private final Map<Integer, MenuButton> buttons = new HashMap<>();

    @Override
    public void set(int slot, @NotNull MenuButton button) {
        this.buttons.put(slot, button);
    }

    @Override
    public @NotNull Optional<MenuButton> get(int slot) {
        return Optional.ofNullable(this.buttons.get(slot));
    }

    @Override
    public boolean contains(int slot) {
        return this.buttons.containsKey(slot);
    }

    @Override
    public void remove(int slot) {
        this.buttons.remove(slot);
    }

    @Override
    public void clear() {
        this.buttons.clear();
    }

    @Override
    public @NotNull Optional<Integer> firstEmptySlot() {
        for (int i = 0; i < this.size; i++) {
            if (!this.buttons.containsKey(i)) {
                return Optional.of(i);
            }
        }
        return Optional.empty();
    }
}
