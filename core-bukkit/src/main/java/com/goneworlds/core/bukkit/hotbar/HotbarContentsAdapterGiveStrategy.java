package com.goneworlds.core.bukkit.hotbar;

import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 7/29/25
 */

@RequiredArgsConstructor
public class HotbarContentsAdapterGiveStrategy implements HotbarGiveStrategy {
    private final HotbarContents contents;
    private final HotbarContentsAdapter contentsAdapter;

    @Override
    public void giveHotbar(@NotNull Player player) {
        this.contentsAdapter.giveHotbar(player, this.contents);
    }
}
