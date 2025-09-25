package com.goneworlds.core.agora.lobbyselector;

import com.goneworlds.core.bukkit.api.menu.MenuService;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonClickContext;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 10/05/2024
 */

public class LobbySelectorHotbarButtonAdapter implements HotbarButtonAdapter {
    private final MenuService menuService;
    private final LobbySelectorMenuOpenHandler lobbySelectorMenuOpenHandler;

    @Inject
    public LobbySelectorHotbarButtonAdapter(
            MenuService menuService,
            LobbySelectorMenuOpenHandler lobbySelectorMenuOpenHandler
    ) {
        this.menuService = menuService;
        this.lobbySelectorMenuOpenHandler = lobbySelectorMenuOpenHandler;
    }

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack itemStack = new ItemStack(Material.BEACON);
        itemStack.editMeta(itemMeta ->
                itemMeta.displayName(Component.text("Lobby Selector", NamedTextColor.AQUA)));
        return itemStack;
    }

    @Override
    public void onClick(@NotNull HotbarButtonClickContext clickContext) {
        this.menuService.openMenu(clickContext.player(), this.lobbySelectorMenuOpenHandler);
    }
}
