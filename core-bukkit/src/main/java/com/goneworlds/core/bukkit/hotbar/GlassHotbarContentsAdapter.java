package com.goneworlds.core.bukkit.hotbar;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 7/29/25
 */

public class GlassHotbarContentsAdapter implements HotbarContentsAdapter {
    private static final HotbarButton GLASS_BUTTON = HotbarButton.of(new ItemStack(Material.GLASS));

    @Override
    public void giveHotbar(@NotNull Player player, @NotNull HotbarContents contents) {
        for (int i = 0; i < 9; i++) {
            contents.set(i, GLASS_BUTTON);
        }
    }
}
