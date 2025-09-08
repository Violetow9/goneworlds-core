package com.goneworlds.core.bukkit.menu;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record MenuAdapter(
        @NotNull MenuOptions options,
        @NotNull MenuTitleProvider titleProvider,
        @NotNull MenuOpenHandler openHandler
) {

    public static @NotNull MenuAdapter of(
            @NotNull MenuOptions options,
            @NotNull MenuTitleProvider titleProvider,
            @NotNull MenuOpenHandler openHandler
    ) {
        return new MenuAdapter(options, titleProvider, openHandler);
    }

    public static @NotNull MenuAdapter of(
            @NotNull MenuTitleProvider titleProvider,
            @NotNull MenuOpenHandler openHandler
    ) {
        return new MenuAdapter(MenuOptions.DEFAULT_OPTIONS, titleProvider, openHandler);
    }
}
