package com.goneworlds.core.bukkit.menu;

import lombok.Builder;

/**
 * Created by Violetow9 on 9/8/25
 */

@Builder
public interface MenuOptions(
        int columns,
        int rows,
        boolean isCloseable
) {

    MenuOptions DEFAULT_OPTIONS = MenuOptions.builder()
            .columns(8)
            .rows(6)
            .isCloseable(true)
            .build();


}
