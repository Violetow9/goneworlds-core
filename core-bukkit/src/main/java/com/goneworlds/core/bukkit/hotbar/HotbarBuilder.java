package com.goneworlds.core.bukkit.hotbar;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 7/29/25
 */

public interface HotbarBuilder {
    @NotNull HotbarBuilder heldItemSlot(int slot);

    @NotNull HotbarBuilder allowItemInteraction(boolean allow);

    @NotNull HotbarBuilder contentsAdapter(@NotNull HotbarContentsAdapter contentsAdapter);

    @NotNull Hotbar build();
}
