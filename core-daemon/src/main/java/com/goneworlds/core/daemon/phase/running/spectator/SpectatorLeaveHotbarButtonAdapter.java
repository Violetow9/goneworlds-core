package com.goneworlds.core.daemon.phase.running.spectator;

import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonClickContext;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/2/25
 */

public class SpectatorLeaveHotbarButtonAdapter implements HotbarButtonAdapter {

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack itemStack = new ItemStack(Material.BAMBOO_DOOR);
        itemStack.editMeta(itemMeta -> itemMeta.displayName(Component.text("Return to lobby", NamedTextColor.RED)));
        return itemStack;
    }

    @Override
    public void onClick(@NotNull HotbarButtonClickContext clickContext) {
        clickContext.player().performCommand("hub");
    }
}
