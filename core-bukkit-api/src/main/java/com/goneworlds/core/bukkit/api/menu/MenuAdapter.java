package com.goneworlds.core.bukkit.api.menu;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record MenuAdapter(
        @NotNull MenuOptions options,
        @NotNull MenuTitleProvider titleProvider,
        @NotNull MenuOpenHandler openHandler,
        @NotNull MenuCloseHandler closeHandler
) {

    public static <T extends
            MenuTitleProvider &
            MenuOpenHandler &
            MenuCloseHandler>
    @NotNull MenuAdapter ofAdapter(
            @NotNull T adapter
    ) {
        return of(adapter, adapter, adapter);
    }

    public static @NotNull MenuAdapter of(
            @NotNull MenuOptions options,
            @NotNull MenuTitleProvider titleProvider,
            @NotNull MenuOpenHandler openHandler,
            @NotNull MenuCloseHandler closeHandler
    ) {
        return new MenuAdapter(options, titleProvider, openHandler, closeHandler);
    }

    public static @NotNull MenuAdapter of(
            @NotNull MenuTitleProvider titleProvider,
            @NotNull MenuOpenHandler openHandler,
            @NotNull MenuCloseHandler closeHandler
    ) {
        return new MenuAdapter(MenuOptions.DEFAULT_OPTIONS, titleProvider, openHandler, closeHandler);
    }
}
