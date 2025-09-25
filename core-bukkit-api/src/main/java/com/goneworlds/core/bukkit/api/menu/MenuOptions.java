package com.goneworlds.core.bukkit.api.menu;

import lombok.Builder;

/**
 * Created by Violetow9 on 9/8/25
 */

@Builder
public record MenuOptions(
        int rows,
        boolean isCloseable
) {

    public static MenuOptions DEFAULT_OPTIONS = MenuOptions.builder()
            .rows(6)
            .isCloseable(true)
            .build();
}
