package com.goneworlds.core.daemon.spectator;

import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonClickContext;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/2/25
 */

@Singleton
public class SpectatorLeaveHotbarButtonAdapter implements HotbarButtonAdapter {
    private final ItemStack itemStack;

    public SpectatorLeaveHotbarButtonAdapter() {
        this.itemStack = ItemStack.of(Material.BAMBOO_DOOR);
        this.itemStack.editMeta(itemMeta ->
                itemMeta.customName(Component.text("Return to lobby", NamedTextColor.RED)
                        .appendSpace()
                        .append(Component.text("(Right-Click)", NamedTextColor.GRAY)))
        );
    }

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        return this.itemStack.clone();
    }

    @Override
    public void onClick(@NotNull HotbarButtonClickContext clickContext) {
        clickContext.player().performCommand("hub");
    }
}
