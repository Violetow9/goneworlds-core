package com.goneworlds.core.daemon.heroes.mirabelle;

import com.goneworlds.core.daemon.heroes.brim.BrimHeroBinding;
import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.kit.KitArmor;
import com.goneworlds.core.daemon.kit.KitItem;
import com.google.inject.Inject;
import com.google.inject.Provider;

import java.util.Map;

public class MirabelleKitProvider implements Provider<Kit> {
    private final Map<Integer, KitItem> items;
    private final Map<KitArmor, KitItem> armor;

    @Inject
    public MirabelleKitProvider(
            @BrimHeroBinding Map<Integer, KitItem> items,
            @BrimHeroBinding Map<KitArmor, KitItem> armor
    ) {
        this.items = items;
        this.armor = armor;
    }

    @Override
    public Kit get() {
        return new Kit("mirabelle_kit", this.items, this.armor);
    }
}
