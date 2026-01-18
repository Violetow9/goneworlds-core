package com.goneworlds.core.daemon.dropout;

import com.goneworlds.core.daemon.kit.identity.KitItemIdentityService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

@Singleton
public class KitDropOutFilter implements DropOutFilter {
    private final KitItemIdentityService kitItemIdentityService;

    @Inject
    public KitDropOutFilter(KitItemIdentityService kitItemIdentityService) {
        this.kitItemIdentityService = kitItemIdentityService;
    }

    @Override
    public boolean shouldDropOut(@NotNull ItemStack itemStack) {
        return !this.kitItemIdentityService.isKitItem(itemStack);
    }
}
