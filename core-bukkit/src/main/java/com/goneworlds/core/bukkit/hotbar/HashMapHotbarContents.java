package com.goneworlds.core.bukkit.hotbar;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * Created by Violetow9 on 17/12/2024
 */

@RequiredArgsConstructor
public class HashMapHotbarContents implements HotbarContents {
    private final HotbarInventory inventory;
    private final Map<Integer, HotbarButton> buttons = new HashMap<>();

    @Override
    public void set(int slot, @NotNull HotbarButton button) {
        this.buttons.put(slot, button);
        this.inventory.set(slot, button.itemSupplier().get());
    }

    @Override
    public void set(int slot, @NotNull Consumer<HotbarButtonBuilder> buttonBuilderConsumer) {
        HotbarButtonBuilder buttonBuilder = null;
        buttonBuilderConsumer.accept(buttonBuilder);
        this.set(slot, buttonBuilder.build());
    }

    @Override
    public void remove(int slot) {
        this.buttons.remove(slot);
        this.inventory.remove(slot);
    }

    @Override
    public @NotNull Optional<HotbarButton> get(int slot) {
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
    public @NotNull Map<Integer, HotbarButton> asMap() {
        return ImmutableMap.copyOf(this.buttons);
    }

    @Override
    public @NotNull Iterator<HotbarButton> iterator() {
        return ImmutableList.copyOf(this.buttons.values()).iterator();
    }
}
