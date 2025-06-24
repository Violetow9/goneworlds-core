package com.goneworlds.core.daemon.phase.running.dropout;

import com.goneworlds.core.daemon.world.WorldPosition;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.List;

/**
 * Created by Violetow9 on 31/01/2025
 */

@RequiredArgsConstructor
public class PlayerDropOut implements DropOut {
    private final Player player;

    @Override
    public @NotNull WorldPosition getPosition() {
        return WorldPosition.fromLocation(this.player.getLocation());
    }

    @Override
    public @NotNull List<ItemStack> getContents() {
        return Arrays.asList(this.player.getInventory().getContents());
    }
}
