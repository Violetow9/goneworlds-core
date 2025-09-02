package com.goneworlds.core.daemon.phase.running.spectator;

import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonClickContext;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/28/25
 */

public class SpectatorTargetChangeHotbarButtonAdapter implements HotbarButtonAdapter {
    private final SpectatorService spectatorService;

    @Inject
    public SpectatorTargetChangeHotbarButtonAdapter(SpectatorService spectatorService) {
        this.spectatorService = spectatorService;
    }

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack itemStack = new ItemStack(Material.CLOCK);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(Component.text("Change target", NamedTextColor.GREEN)
                .append(Component.space())
                .append(Component.text("(Right click)", NamedTextColor.GRAY)));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    @Override
    public void onClick(@NotNull HotbarButtonClickContext clickContext) {
        clickContext.player().closeInventory(InventoryCloseEvent.Reason.PLAYER);
        this.spectatorService.changeTarget(clickContext.player());
    }
}
