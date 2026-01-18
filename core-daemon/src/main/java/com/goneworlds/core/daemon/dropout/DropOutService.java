package com.goneworlds.core.daemon.dropout;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 31/01/2025
 */

@Singleton
public class DropOutService {
    private final DropOutStrategy dropOutStrategy;
    private final DropOutFilter dropOutFilter;

    @Inject
    public DropOutService(
            DropOutStrategy dropOutStrategy,
            DropOutFilter dropOutFilter
    ) {
        this.dropOutStrategy = dropOutStrategy;
        this.dropOutFilter = dropOutFilter;
    }

    public void dropOut(@NotNull DropOut dropOut) {
        for (ItemStack content : dropOut.contents()) {
            if (content == null) {
                continue;
            }
            if (this.dropOutFilter.shouldDropOut(content)) {
                this.dropOutStrategy.dropItem(content, dropOut.position());
            }
        }
    }
}
