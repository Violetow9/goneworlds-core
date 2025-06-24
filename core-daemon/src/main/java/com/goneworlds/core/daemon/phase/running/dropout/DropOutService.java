package com.goneworlds.core.daemon.phase.running.dropout;

import com.goneworlds.core.daemon.phase.running.world.GameWorldBinding;
import com.google.inject.Inject;
import org.bukkit.World;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 31/01/2025
 */

public class DropOutService {
    private final World world;

    @Inject
    public DropOutService(@GameWorldBinding World world) {
        this.world = world;
    }

    public void dropOut(
            @NotNull DropOut dropOut,
            @NotNull DropOutFilter dropOutFilter
    ) {
        for (ItemStack content : dropOut.getContents()) {
            if (content == null) {
                continue;
            }
            if (dropOutFilter.shouldDropOut(content)) {
                this.world.dropItemNaturally(
                        dropOut.getPosition().toLocation(this.world),
                        content
                );
            }
        }
    }
}
