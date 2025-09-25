package com.goneworlds.core.bukkit.menu;

import com.goneworlds.core.bukkit.api.menu.MenuButton;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/25/25
 */

@RequiredArgsConstructor
public class MenuView {
    private final Player player;
    private final MenuInventory inventory;
    private final MenuContents contents;

    public void set(int slot, @NotNull MenuButton button) {
        this.contents.set(slot, button.clickHandler());
        this.inventory.set(slot, button.itemProvider().getItem(this.player));
    }

    public void remove(int slot) {
        this.contents.remove(slot);
        this.inventory.remove(slot);
    }

    public void clear() {
        this.contents.clear();
        this.inventory.clear();
    }

    public boolean contains(int slot) {
        return this.contents.contains(slot);
    }
}
