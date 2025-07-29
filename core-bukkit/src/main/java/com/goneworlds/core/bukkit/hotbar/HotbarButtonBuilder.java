package com.goneworlds.core.bukkit.hotbar;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 7/29/25
 */

public class HotbarButtonBuilder {
    private static final @NotNull HotbarButtonItemProvider DEFAULT_HOTBAR_ITEM_PROVIDER = () -> new ItemStack(Material.AIR);
    private static final @NotNull HotbarButtonClickHandler DEFAULT_HOTBAR_BUTTON_CLICK_HANDLER = context -> {
    };

    private @NotNull HotbarButtonItemProvider itemProvider = DEFAULT_HOTBAR_ITEM_PROVIDER;
    private @NotNull HotbarButtonClickHandler clickHandler = DEFAULT_HOTBAR_BUTTON_CLICK_HANDLER;

    public static @NotNull HotbarButtonBuilder create() {
        return new HotbarButtonBuilder();
    }

    public @NotNull HotbarButtonBuilder itemProvider(@NotNull HotbarButtonItemProvider itemProvider) {
        this.itemProvider = itemProvider;
        return this;
    }

    public @NotNull HotbarButtonBuilder clickHandler(@NotNull HotbarButtonClickHandler clickHandler) {
        this.clickHandler = clickHandler;
        return this;
    }

    public @NotNull HotbarButton build() {
        return HotbarButton.of(this.itemProvider, this.clickHandler);
    }
}
