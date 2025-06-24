package com.goneworlds.core.agora.hero.selection.leave;

import com.goneworlds.core.bukkit.menu.MenuButtonAdapter;
import com.goneworlds.core.bukkit.menu.MenuButtonClickContext;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionLeaveButton implements MenuButtonAdapter {

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack itemStack = new ItemStack(Material.BARRIER);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(Component.text("Leave hero selection", NamedTextColor.RED));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    @Override
    public void onClick(@NotNull MenuButtonClickContext context) {
        context.player().closeInventory(InventoryCloseEvent.Reason.PLAYER);
    }
}
