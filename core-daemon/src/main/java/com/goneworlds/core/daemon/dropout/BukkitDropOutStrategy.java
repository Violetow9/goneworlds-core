package com.goneworlds.core.daemon.dropout;

import com.goneworlds.core.daemon.phase.running.world.GameWorldBinding;
import com.goneworlds.core.daemon.world.WorldPosition;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.World;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

@Singleton
public class BukkitDropOutStrategy implements DropOutStrategy {
    private final World world;

    @Inject
    public BukkitDropOutStrategy(@GameWorldBinding World world) {
        this.world = world;
    }

    @Override
    public void dropItem(@NotNull ItemStack itemStack, @NotNull WorldPosition position) {
        this.world.dropItemNaturally(position.toLocation(this.world), itemStack);
    }
}
