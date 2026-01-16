package com.goneworlds.core.daemon.heroes.amir;

import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.kit.KitItem;
import com.google.inject.Inject;
import com.google.inject.Provider;

import java.util.Map;

public class AmirKitProvider implements Provider<Kit> {
    private final Map<Integer, KitItem> items;

    @Inject
    public AmirKitProvider(@AmirHeroBinding Map<Integer, KitItem> items) {
        this.items = items;
    }

    @Override
    public Kit get() {
        return new Kit("amir_kit", this.items, null);
    }
}
