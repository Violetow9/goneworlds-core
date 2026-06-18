package com.goneworlds.core.daemon.dropout;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

/**
 * Created by Violetow9 on 31/01/2025
 */

@Singleton
public class CompositeDropOutFilter implements DropOutFilter {
    private final Set<DropOutFilter> dropOutFilters;

    @Inject
    public CompositeDropOutFilter(Set<DropOutFilter> dropOutFilters) {
        this.dropOutFilters = dropOutFilters;
    }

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
