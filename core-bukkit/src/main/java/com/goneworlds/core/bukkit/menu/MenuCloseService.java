package com.goneworlds.core.bukkit.menu;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 14/12/2024
 */

public class MenuCloseService {
    private final TaskService taskService;
    private final MenuRepository menuRepository;

    @Inject
    public MenuCloseService(
            TaskService taskService,
            MenuRepository menuRepository
    ) {
        this.taskService = taskService;
        this.menuRepository = menuRepository;
    }

    public void handleClose(@NotNull Player player, @NotNull InventoryCloseEvent.Reason reason) {
        if (reason != InventoryCloseEvent.Reason.PLAYER) {
            return;
        }

        MenuEntry menuEntry = this.menuRepository.findByPlayerId(player.getUniqueId())
                .orElseThrow();
        if (!menuEntry.isCloseable()) {
            this.taskService.newSyncTask(() ->
                    player.openInventory(menuEntry.inventoryView())
            ).execute();
            return;
        }

        menuEntry.closeHandler().onClose(player);
        this.menuRepository.remove(player.getUniqueId());
    }
}
