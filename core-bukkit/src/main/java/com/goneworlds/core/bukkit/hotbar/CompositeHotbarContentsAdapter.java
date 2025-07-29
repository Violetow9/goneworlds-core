package com.goneworlds.core.bukkit.hotbar;

import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 7/29/25
 */

@RequiredArgsConstructor
public class CompositeHotbarContentsAdapter implements HotbarContentsAdapter {
    private final List<HotbarContentsAdapter> adapters;

    @Override
    public void giveHotbar(@NotNull Player player, @NotNull HotbarContents contents) {
        for (HotbarContentsAdapter adapter : this.adapters) {
            adapter.giveHotbar(player, contents);
        }
    }
}
