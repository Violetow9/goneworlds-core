package com.goneworlds.core.bukkit.api.menu;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record MenuButton(
        @NotNull MenuButtonItemProvider itemProvider,
        @NotNull MenuButtonClickHandler clickHandler
) {

    public static final @NotNull MenuButton CLOSE_BUTTON = new MenuButton(player -> {
        ItemStack itemStack = new ItemStack(Material.BARRIER);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(Component.text("Close", NamedTextColor.RED));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }, context -> context.player().closeInventory(InventoryCloseEvent.Reason.PLAYER));

    private static final @NotNull MenuButtonClickHandler DEFAULT_CLICK_HANDLER = context -> {
    };

    public static @NotNull MenuButton of(
            @NotNull MenuButtonItemProvider itemProvider,
            @NotNull MenuButtonClickHandler clickHandler
    ) {
        return new MenuButton(itemProvider, clickHandler);
    }

    public static <T extends MenuButtonItemProvider & MenuButtonClickHandler> @NotNull MenuButton ofAdapter(
            @NotNull T buttonAdapter
    ) {
        return of(buttonAdapter, buttonAdapter);
    }


    public static @NotNull MenuButton of(
            @NotNull ItemStack itemStack,
            @NotNull MenuButtonClickHandler clickHandler
    ) {
        return of(player -> itemStack, clickHandler);
    }

    public static @NotNull MenuButton of(
            @NotNull Supplier<ItemStack> itemStackSupplier,
            @NotNull MenuButtonClickHandler clickHandler
    ) {
        return of(player -> itemStackSupplier.get(), clickHandler);
    }

    public static @NotNull MenuButton of(
            @NotNull Supplier<ItemStack> itemStackSupplier
    ) {
        return of(itemStackSupplier.get());
    }

    public static @NotNull MenuButton of(@NotNull MenuButtonItemProvider itemProvider) {
        return of(itemProvider, DEFAULT_CLICK_HANDLER);
    }

    public static @NotNull MenuButton of(@NotNull ItemStack itemStack) {
        return of(player -> itemStack, DEFAULT_CLICK_HANDLER);
    }
}
