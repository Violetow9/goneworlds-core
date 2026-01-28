package com.goneworlds.core.daemon.dropout;

import com.goneworlds.core.daemon.world.WorldPosition;
import com.goneworlds.core.daemon.world.WorldService;
import com.goneworlds.core.daemon.world.WorldType;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.World;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

@Singleton
public class BukkitDropOutStrategy implements DropOutStrategy {
    private final WorldService worldService;

    @Inject
    public BukkitDropOutStrategy(WorldService worldService) {
        this.worldService = worldService;
    }

    @Override
    public void dropItem(@NotNull ItemStack itemStack, @NotNull WorldPosition position) {
        World world = this.worldService.getWorld(WorldType.GAME);
        world.dropItemNaturally(position.toLocation(world), itemStack);
    }
}
