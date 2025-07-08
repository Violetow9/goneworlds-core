package com.goneworlds.core.bukkit.hotbar;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record HotbarButton(
        @NotNull Supplier<ItemStack> itemSupplier,
        @NotNull Consumer<HotbarButtonClickContext> clickConsumer
) {

    private static final @NotNull Consumer<HotbarButtonClickContext> EMPTY_CLICK_CONSUMER = context -> {
    };

    public static @NotNull HotbarButton of(
            @NotNull Player player,
            @NotNull HotbarButtonAdapter buttonAdapter
    ) {
        return of(
                () -> buttonAdapter.getItem(player),
                buttonAdapter::onClick
        );
    }

    public static @NotNull HotbarButton of(@NotNull Supplier<ItemStack> itemSupplier, @NotNull Consumer<HotbarButtonClickContext> clickConsumer) {
        return new HotbarButton(itemSupplier, clickConsumer);
    }

    public static @NotNull HotbarButton of(@NotNull ItemStack itemStack, @NotNull Consumer<HotbarButtonClickContext> clickConsumer) {
        return of(() -> itemStack, clickConsumer);
    }

    public static @NotNull HotbarButton of(@NotNull Supplier<ItemStack> itemSupplier) {
        return of(itemSupplier, EMPTY_CLICK_CONSUMER);
    }

    public static @NotNull HotbarButton of(@NotNull ItemStack itemStack) {
        return of(() -> itemStack, EMPTY_CLICK_CONSUMER);
    }
}
