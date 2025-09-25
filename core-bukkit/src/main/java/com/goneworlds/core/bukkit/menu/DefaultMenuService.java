package com.goneworlds.core.bukkit.menu;

import com.goneworlds.core.bukkit.api.menu.MenuAdapter;
import com.goneworlds.core.bukkit.api.menu.MenuButtons;
import com.goneworlds.core.bukkit.api.menu.MenuService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/25/25
 */

public class DefaultMenuService implements MenuService {
    private static final int MAX_COLUMNS = 9;

    private final MenuRepository menuRepository;
    private final MenuSlotConverter menuSlotConverter;
    private final BukkitInventoryFactory bukkitInventoryFactory;

    @Inject
    public DefaultMenuService(
            MenuRepository menuRepository,
            MenuSlotConverter menuSlotConverter,
            BukkitInventoryFactory bukkitInventoryFactory
    ) {
        this.menuRepository = menuRepository;
        this.menuSlotConverter = menuSlotConverter;
        this.bukkitInventoryFactory = bukkitInventoryFactory;
    }

    @Override
    public void openMenu(@NotNull Player player, @NotNull MenuAdapter menuAdapter) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());
        Preconditions.checkNotNull(menuAdapter);

        Inventory inventory = this.bukkitInventoryFactory.createChestInventory(
                MAX_COLUMNS * menuAdapter.options().rows(),
                menuAdapter.titleProvider().getTitle(player)
        );
        int size = inventory.getSize();

        InventoryView inventoryView = player.openInventory(inventory);
        if (inventoryView == null) {
            throw new IllegalStateException();
        }

        MenuInventory menuInventory = new MenuInventoryView(inventoryView);
        MenuContents menuContents = new HashMapMenuContents();
        MenuView view = new MenuView(player, menuInventory, menuContents);
        Menu menu = new Menu(menuAdapter, menuInventory, menuContents);

        this.menuRepository.save(player.getUniqueId(), menu);

        MenuButtons buttons = new DefaultMenuButtons(
                MAX_COLUMNS,
                menuAdapter.options().rows(),
                inventory.getSize(),
                this.menuSlotConverter,
                view
        );
        menuAdapter.openHandler().handleOpen(player, buttons);
    }

    @Override
    public void closeMenu(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        Menu menu = this.menuRepository.findByPlayerId(player.getUniqueId()).orElse(null);
        if (menu == null) {
            return;
        }

        this.menuRepository.remove(player.getUniqueId());
        player.closeInventory(InventoryCloseEvent.Reason.PLUGIN);
    }
}
