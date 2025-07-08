package com.goneworlds.core.bukkit.hotbar;

import lombok.RequiredArgsConstructor;
import lombok.experimental.Delegate;

/**
 * Created by Violetow9 on 7/8/25
 */

@RequiredArgsConstructor
public class HotbarAdapterDecorator implements HotbarAdapter {
    @Delegate
    private final HotbarAdapter hotbarAdapter;
}
