package com.goneworlds.core.bukkit.hotbar;

import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;

/**
 * Created by Violetow9 on 17/12/2024
 */

@RequiredArgsConstructor
public class HashMapHotbarContents implements HotbarContents {
    private final Player player;
    private final HotbarInventory inventory;
    private final Map<Integer, HotbarButtonAdapter> buttons = new HashMap<>();

    @Override
    public void set(int slot, @NotNull HotbarButtonAdapter buttonAdapter) {
        Preconditions.checkArgument(slot >= 0);
        Preconditions.checkArgument(slot < this.inventory.size());
        Preconditions.checkNotNull(buttonAdapter);

        this.buttons.put(slot, buttonAdapter);
        this.inventory.set(slot, buttonAdapter.getItem(this.player));
    }

    @Override
    public void remove(int slot) {
        this.buttons.remove(slot);
        this.inventory.remove(slot);
    }

    @Override
    public @NotNull Optional<HotbarButtonAdapter> get(int slot) {
        return Optional.ofNullable(this.buttons.get(slot));
    }

    @Override
    public boolean exists(int slot) {
        return this.buttons.containsKey(slot);
    }

    @Override
    public void clear() {
        this.buttons.clear();
        this.inventory.clear();
    }

    @Override
    public @NotNull Map<Integer, HotbarButtonAdapter> asMap() {
        return ImmutableMap.copyOf(this.buttons);
    }

    @Override
    public @NotNull Iterator<HotbarButtonAdapter> iterator() {
        return ImmutableList.copyOf(this.buttons.values()).iterator();
    }
}
