package com.goneworlds.core.bukkit.menu;

import com.goneworlds.core.bukkit.api.menu.MenuButtonClickHandler;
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
    private final Map<Integer, MenuButtonClickHandler> buttons = new HashMap<>();

    @Override
    public void set(int slot, @NotNull MenuButtonClickHandler clickHandler) {
        this.buttons.put(slot, clickHandler);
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
    public @NotNull Optional<MenuButtonClickHandler> get(int slot) {
        return Optional.ofNullable(this.buttons.get(slot));
    }

    @Override
    public boolean contains(int slot) {
        return this.buttons.containsKey(slot);
    }
}
