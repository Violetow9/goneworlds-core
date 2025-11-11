package com.goneworlds.core.bukkit.menu;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Created by Violetow9 (Paquito) on 5/16/24
 */

public interface MenuContents {
    void set(int slot, @NotNull MenuButtonClickHandler clickHandler);

    void remove(int slot);

    void clear();

    @NotNull
    Optional<MenuButtonClickHandler> get(int slot);

    boolean contains(int slot);
}
