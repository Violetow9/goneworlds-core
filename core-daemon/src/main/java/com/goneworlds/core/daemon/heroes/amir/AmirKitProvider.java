package com.goneworlds.core.daemon.heroes.amir;

import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.kit.KitArmor;
import com.goneworlds.core.daemon.kit.KitItem;
import com.google.inject.Inject;
import com.google.inject.Provider;

import java.util.Map;

public class AmirKitProvider implements Provider<Kit> {
    private final Map<Integer, KitItem> items;
    private final Map<KitArmor, KitItem> armor;

    @Inject
    public AmirKitProvider(
            @AmirHeroBinding Map<Integer, KitItem> items,
            @AmirHeroBinding Map<KitArmor, KitItem> armor
    ) {
        this.items = items;
        this.armor = armor;
    }

    @Override
    public Kit get() {
        return new Kit("amir_kit", this.items, this.armor);
    }
}
