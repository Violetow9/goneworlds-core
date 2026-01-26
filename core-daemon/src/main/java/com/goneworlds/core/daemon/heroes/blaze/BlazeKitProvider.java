package com.goneworlds.core.daemon.heroes.blaze;

import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.kit.KitArmor;
import com.goneworlds.core.daemon.kit.KitItem;
import com.google.inject.Inject;
import com.google.inject.Provider;

import java.util.Map;

public class BlazeKitProvider implements Provider<Kit> {
    private final Map<Integer, KitItem> items;
    private final Map<KitArmor, KitItem> armor;

    @Inject
    public BlazeKitProvider(
            @BlazeHeroBinding Map<Integer, KitItem> items,
            @BlazeHeroBinding Map<KitArmor, KitItem> armor
    ) {
        this.items = items;
        this.armor = armor;
    }

    @Override
    public Kit get() {
        return new Kit("amir_kit", this.items, this.armor);
    }
}
