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

    public void giveHotbar(@NotNull Player player, @NotNull Hotbar hotbar) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(hotbar);
        Preconditions.checkArgument(player.isConnected());

        this.hotbarRepository.removeHotbar(player.getUniqueId());
        player.getInventory().clear();

        HotbarInventory inventory = new BukkitHotbarInventory(player.getInventory());
        HotbarContents contents = new HashMapHotbarContents(player, inventory);
        HotbarEntry entry = new HotbarEntry(player.getUniqueId(), hotbar, contents);

        this.hotbarRepository.addHotbar(player.getUniqueId(), entry);

        hotbar.adapter().execute(player, contents);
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
