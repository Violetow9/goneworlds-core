package com.goneworlds.core.daemon.phase.running.dropout;

import lombok.RequiredArgsConstructor;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 31/01/2025
 */

@RequiredArgsConstructor
public class CompositeDropOutFilter implements DropOutFilter {
    private final List<DropOutFilter> dropOutFilters;

    @Override
    public boolean shouldDropOut(@NotNull ItemStack itemStack) {
        for (DropOutFilter dropOutFilter : this.dropOutFilters) {
            if (!dropOutFilter.shouldDropOut(itemStack)) {
                return false;
            }
        }
        return true;
    }
}
