package com.goneworlds.core.bukkit.menu;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 (Paquito) on 26/05/2024
 */

public class MenuService {
    private final MenuSlotConverter menuSlotConverter;
    private final MenuRepository menuRepository;
    private final BukkitInventoryFactory bukkitInventoryFactory;

    @Inject
    public MenuService(
            MenuSlotConverter menuSlotConverter,
            MenuRepository menuRepository,
            BukkitInventoryFactory bukkitInventoryFactory
    ) {
        this.menuSlotConverter = menuSlotConverter;
        this.menuRepository = menuRepository;
        this.bukkitInventoryFactory = bukkitInventoryFactory;
    }

    public @NotNull Optional<MenuEntry> getMenuEntry(@NotNull UUID playerId) {
        Preconditions.checkNotNull(playerId);
        return this.menuRepository.findByPlayerId(playerId);
    }

    public void openMenu(@NotNull Player player, @NotNull MenuAdapter menuAdapter) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());
        Preconditions.checkNotNull(menuAdapter);

        Inventory inventory = this.bukkitInventoryFactory.createChestInventory(
                9 * menuAdapter.options().rows(),
                menuAdapter.titleProvider().getTitle(player)
        );
        InventoryView inventoryView = player.openInventory(inventory);
        if (inventoryView == null) {
            throw new IllegalStateException();
        }

        MenuInventory menuInventory = new MenuInventoryView(inventoryView);
        MenuContents menuContents = new HashMapMenuContents();

        Menu menu = new DefaultMenu(
                player,
                9,
                menuAdapter.options().rows(),
                this.menuSlotConverter,
                menuInventory,
                menuContents
        );

        MenuEntry menuEntry = new MenuEntry(
                player.getUniqueId(),
                menu,
                menuContents,
                menuConfig.isCloseable(),
                menuConfig.closeHandler(),
                inventoryView
        );
        this.menuRepository.save(player.getUniqueId(), menuEntry);
    }

    public void closeMenu(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());
        this.menuRepository.remove(player.getUniqueId());
        player.closeInventory(InventoryCloseEvent.Reason.PLUGIN);
    }
}
