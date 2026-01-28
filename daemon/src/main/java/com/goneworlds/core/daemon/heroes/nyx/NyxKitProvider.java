package com.goneworlds.core.daemon.heroes.nyx;

import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.kit.KitArmor;
import com.goneworlds.core.daemon.kit.KitItem;
import com.google.inject.Inject;
import com.google.inject.Provider;

import java.util.Map;

public class NyxKitProvider implements Provider<Kit> {
    private final Map<Integer, KitItem> items;
    private final Map<KitArmor, KitItem> armor;

    @Inject
    public NyxKitProvider(
            @NyxHeroBinding Map<Integer, KitItem> items,
            @NyxHeroBinding Map<KitArmor, KitItem> armor
    ) {
        this.items = items;
        this.armor = armor;
    }

    @Override
    public Kit get() {
        return new Kit("nyx_kit", this.items, this.armor);
    }
}
