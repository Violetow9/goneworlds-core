package com.goneworlds.core.agora.hero.selection.leave;

import com.goneworlds.core.bukkit.menu.MenuButtonAdapter;
import com.goneworlds.core.bukkit.menu.MenuButtonClickContext;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionLeaveButton implements MenuButtonAdapter {

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack itemStack = new ItemStack(Material.BARRIER);
        itemStack.editMeta(itemMeta -> {
            itemMeta.displayName(Component.text("Leave hero selection", NamedTextColor.RED));
            itemMeta.lore(List.of(
                    Component.empty(),
                    Component.text("Click to leave the hero selection queue", NamedTextColor.YELLOW)
            ));
            itemMeta.addItemFlags(ItemFlag.values());
        });
        return itemStack;
    }

    @Override
    public void onClick(@NotNull MenuButtonClickContext context) {
        context.player().closeInventory(InventoryCloseEvent.Reason.PLAYER);
    }
}
