package com.goneworlds.core.daemon.heroes.niamh;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.hero.Hero;
import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.kit.KitArmor;
import com.goneworlds.core.daemon.kit.KitItem;
import com.goneworlds.core.daemon.kit.PickaxeKitItemProvider;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

public class NiamhHeroModule extends AbstractModule {
    public static final String HERO_ID = "niamh";

    @Override
    protected void configure() {
        MapBinder.newMapBinder(binder(), KitArmor.class, KitItem.class, NiamhHeroBinding.class);

        MapBinder.newMapBinder(binder(), Integer.class, KitItem.class, NiamhHeroBinding.class)
                .addBinding(0)
                .toProvider(NiamhAppleKitItemProvider.class)
                .in(Singleton.class);
        MapBinder.newMapBinder(binder(), Integer.class, KitItem.class, NiamhHeroBinding.class)
                .addBinding(1)
                .toProvider(PickaxeKitItemProvider.class)
                .in(Singleton.class);

        bind(Abilities.class)
                .annotatedWith(NiamhHeroBinding.class)
                .toProvider(NiamhAbilitiesProvider.class)
                .in(Singleton.class);

        bind(Kit.class)
                .annotatedWith(NiamhHeroBinding.class)
                .toProvider(NiamhKitProvider.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, Hero.class)
                .addBinding(HERO_ID)
                .toProvider(NiamhHeroProvider.class)
                .in(Singleton.class);
    }
}
