package com.goneworlds.agora.heroselection.clear;

import com.goneworlds.core.bukkit.api.menu.MenuButtonClickContext;
import com.goneworlds.core.bukkit.api.menu.MenuButtonClickHandler;
import com.goneworlds.core.bukkit.api.menu.MenuButtonItemProvider;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 29/06/2025
 */

public class ClearMenuButtonAdapter implements MenuButtonItemProvider, MenuButtonClickHandler {
    private final ClearService clearService;

    @Inject
    public ClearMenuButtonAdapter(ClearService clearService) {
        this.clearService = clearService;
    }

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack itemStack = new ItemStack(Material.ARROW);
        itemStack.editMeta(itemMeta -> {
            itemMeta.displayName(Component.text(
                    "Clear selection",
                    NamedTextColor.RED,
                    TextDecoration.BOLD)
            );
            itemMeta.lore(List.of(
                    Component.empty(),
                    Component.text("Click to clear your hero selection", NamedTextColor.YELLOW)
            ));
            itemMeta.addItemFlags(ItemFlag.values());
        });
        return itemStack;
    }

    @Override
    public void onClick(@NotNull MenuButtonClickContext context) {
        this.clearService.clear(context.player());
    }
}
