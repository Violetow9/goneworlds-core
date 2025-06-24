package com.goneworlds.core.bukkit.hotbar;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class DefaultHotbarService implements HotbarService {
    private final HotbarContentsRepository hotbarContentsRepository;

    @Inject
    public DefaultHotbarService(HotbarContentsRepository hotbarContentsRepository) {
        this.hotbarContentsRepository = hotbarContentsRepository;
    }

    @Override
    public @NotNull Hotbar createHotbar(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        this.hotbarContentsRepository.remove(player.getUniqueId());
        player.getInventory().clear();
        player.updateInventory();

        HotbarInventory hotbarInventory = new BukkitHotbarInventory(player.getInventory());
        HotbarContents hotbarContents = new DefaultHotbarContents();
        Hotbar hotbar = new DefaultHotbar(player, hotbarInventory, hotbarContents);
        this.hotbarContentsRepository.save(player.getUniqueId(), hotbarContents);

        return hotbar;
    }

    @Override
    public void openHotbar(@NotNull Player player, @NotNull HotbarAdapter hotbarAdapter) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());
        Preconditions.checkNotNull(hotbarAdapter);

        Hotbar hotbar = createHotbar(player);
        hotbarAdapter.execute(player, hotbar);
    }

    @Override
    public void removeHotbar(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        this.hotbarContentsRepository.remove(player.getUniqueId());

        player.getInventory().clear();
        player.updateInventory();
    }
}
