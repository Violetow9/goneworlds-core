package com.goneworlds.core.bukkit.hotbar;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 30/05/2024
 */

public class HotbarService {
    private final HotbarRepository hotbarRepository;

    @Inject
    public HotbarService(HotbarRepository hotbarRepository) {
        this.hotbarRepository = hotbarRepository;
    }

    public @NotNull HotbarBuilder create() {
        return
    }

    public void giveHotbar(@NotNull Player player, @NotNull HotbarAdapter hotbarAdapter) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(hotbarAdapter);
        Preconditions.checkArgument(player.isConnected());

        this.hotbarRepository.removeHotbar(player.getUniqueId());
        player.getInventory().clear();

        HotbarInventory inventory = new BukkitHotbarInventory(player.getInventory());
        HotbarOptions options = new HotbarOptions();
        HashMapHotbarContents contents = new HashMapHotbarContents(inventory);

        hotbarAdapter.execute(player, options, contents);

        Hotbar hotbar = new Hotbar(options.
                getHeldItemSlot(),
                options.isAllowItemInteraction(),
                contents
        );

        this.hotbarRepository.addHotbar(player.getUniqueId(), hotbar);
        player.updateInventory();
    }

    public void removeHotbar(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        this.hotbarRepository.removeHotbar(player.getUniqueId());
        player.getInventory().clear();
        player.updateInventory();
    }
}
