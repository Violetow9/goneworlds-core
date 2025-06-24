package com.goneworlds.core.bukkit.menu;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record MenuButton(@NotNull Supplier<ItemStack> itemSupplier,
                         @NotNull Consumer<MenuButtonClickContext> clickConsumer) {

    public static final @NotNull MenuButton CLOSE_BUTTON = new MenuButton(() -> {
        ItemStack itemStack = new ItemStack(Material.BARRIER);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(Component.text("Close", NamedTextColor.RED));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }, context -> context.player().closeInventory(InventoryCloseEvent.Reason.PLAYER));

    private static final @NotNull Consumer<MenuButtonClickContext> EMPTY_CLICK_CONSUMER = context -> {
    };

    public static @NotNull MenuButton of(@NotNull Supplier<ItemStack> itemSupplier, @NotNull Consumer<MenuButtonClickContext> clickConsumer) {
        return new MenuButton(itemSupplier, clickConsumer);
    }

    public static @NotNull MenuButton of(@NotNull ItemStack itemStack, @NotNull Consumer<MenuButtonClickContext> clickConsumer) {
        return of(() -> itemStack, clickConsumer);
    }

    public static @NotNull MenuButton of(@NotNull Supplier<ItemStack> itemSupplier) {
        return of(itemSupplier, EMPTY_CLICK_CONSUMER);
    }

    public static @NotNull MenuButton of(@NotNull ItemStack itemStack) {
        return of(() -> itemStack, EMPTY_CLICK_CONSUMER);
    }
}
