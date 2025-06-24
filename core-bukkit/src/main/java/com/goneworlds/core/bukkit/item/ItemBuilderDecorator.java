package com.goneworlds.core.bukkit.item;

import lombok.RequiredArgsConstructor;
import lombok.experimental.Delegate;

/**
 * Created by Violetow9 on 12/16/24
 */

@RequiredArgsConstructor
public class ItemBuilderDecorator implements ItemBuilder {
    @Delegate
    private final ItemBuilder itemBuilder;
}
