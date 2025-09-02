package com.goneworlds.core.bukkit.hotbar.button;

import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Created by Violetow9 on 7/8/25
 */

@RequiredArgsConstructor
public class RightClickSuffixHotbarButtonAdapter implements HotbarButtonAdapter {
    private final HotbarButtonAdapter hotbarButtonAdapter;

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack item = this.hotbarButtonAdapter.getItem(player);
        if (!item.getItemMeta().hasCustomName()) {
            return item;
        }
        Component baseName = Optional
                .ofNullable(item.getItemMeta().customName())
                .orElse(Component.empty());

        item.editMeta(itemMeta -> itemMeta.customName(baseName
                .appendSpace()
                .append(Component.text("(Right Click)", NamedTextColor.YELLOW))
        ));
        return item;
    }

    @Override
    public void onClick(@NotNull HotbarButtonClickContext clickContext) {
        this.hotbarButtonAdapter.onClick(clickContext);
    }
}
