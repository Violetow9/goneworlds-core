package com.goneworlds.core.bukkit.hotbar;

import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

@RequiredArgsConstructor
public class DefaultHotbar implements Hotbar {
    private final Player player;
    private final HotbarInventory inventory;
    private final HotbarContents contents;

    @Override
    public void add(@NotNull HotbarButton button) {
        int biggestSlot = 0;
        for (int slot = 0; slot < this.inventory.size(); slot++) {
            if (!this.contents.exists(slot)) {
                biggestSlot = slot;
                break;
            }
        }
        int newSlot = biggestSlot + 1;
        if (newSlot > this.inventory.size()) {
            throw new IllegalStateException();
        }
        this.set(newSlot, button);
    }

    @Override
    public void add(@NotNull HotbarButtonAdapter buttonAdapter) {
        this.add(HotbarButton.of(() -> buttonAdapter.getItem(this.player), buttonAdapter::onClick));
    }

    @Override
    public void set(int slot, @NotNull HotbarButton button) {
        if (this.contents.get(slot).isPresent()) {
            this.contents.remove(slot);
        }

        this.contents.set(slot, button.clickConsumer());
        this.inventory.set(slot, button.itemSupplier().get());
    }

    @Override
    public void set(int slot, @NotNull HotbarButtonAdapter buttonAdapter) {
        this.set(slot, HotbarButton.of(() -> buttonAdapter.getItem(this.player), buttonAdapter::onClick));
    }

    @Override
    public void remove(int slot) {
        this.contents.remove(slot);
        this.inventory.remove(slot);
    }

    @Override
    public void clear() {
        this.contents.clear();
        this.inventory.clear();
    }
}
