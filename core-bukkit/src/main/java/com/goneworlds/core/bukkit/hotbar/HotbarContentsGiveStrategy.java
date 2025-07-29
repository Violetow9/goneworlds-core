package com.goneworlds.core.bukkit.hotbar;

import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 7/29/25
 */

@RequiredArgsConstructor
public class HotbarContentsGiveStrategy implements HotbarGiveStrategy {
    private final HashMapHotbarContents contents;

    @Override
    public void giveHotbar(@NotNull Player player) {

    }
}
