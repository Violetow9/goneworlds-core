package com.goneworlds.core.bukkit.menu;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Created by Violetow9 (Paquito) on 5/16/24
 */

public interface MenuContents {
    void add(@NotNull MenuButton button);

    void set(int slot, @NotNull MenuButton button);

    void set(@NotNull MenuSlot slot, @NotNull MenuButton button);

    void fill(@NotNull MenuFiller filler);

    @NotNull
    Optional<MenuButton> get(int slot);

    boolean contains(int slot);

    void remove(int slot);

    void clear();
}
