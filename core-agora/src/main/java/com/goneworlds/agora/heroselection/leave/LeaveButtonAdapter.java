package com.goneworlds.agora.heroselection.leave;

import com.goneworlds.core.bukkit.menu.MenuButtonClickContext;
import com.goneworlds.core.bukkit.menu.MenuButtonClickHandler;
import com.goneworlds.core.bukkit.menu.MenuButtonItemProvider;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class LeaveButtonAdapter implements MenuButtonClickHandler, MenuButtonItemProvider {
    private final LeaveService leaveService;
    private final ItemStack item;

    @Inject
    public LeaveButtonAdapter(LeaveService leaveService) {
        this.leaveService = leaveService;
        this.item = ItemStack.of(Material.BARRIER);
        this.item.editMeta(itemMeta -> {
            itemMeta.customName(text("Leave hero selection", NamedTextColor.RED));
            itemMeta.lore(List.of(
                    Component.empty(),
                    text("Click to leave the hero selection queue", NamedTextColor.YELLOW)
            ));
            itemMeta.addItemFlags(ItemFlag.values());
        });
    }

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        return this.item.clone();
    }

    @Override
    public void onClick(@NotNull MenuButtonClickContext context) {
        this.leaveService.leaveHeroSelection(context.player());
    }
}
