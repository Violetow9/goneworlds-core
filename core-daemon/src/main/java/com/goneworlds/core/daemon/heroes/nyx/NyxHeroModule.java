package com.goneworlds.core.daemon.heroes.nyx;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.hero.Hero;
import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.kit.KitArmor;
import com.goneworlds.core.daemon.kit.KitItem;
import com.goneworlds.core.daemon.kit.PickaxeKitItemProvider;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

public class NyxHeroModule extends AbstractModule {
    public static final String HERO_ID = "nyx";

    @Override
    protected void configure() {
        MapBinder.newMapBinder(binder(), KitArmor.class, KitItem.class, NyxHeroBinding.class);

        MapBinder.newMapBinder(binder(), Integer.class, KitItem.class, NyxHeroBinding.class)
                .addBinding(0)
                .toProvider(NyxBladeKitItemProvider.class)
                .in(Singleton.class);
        MapBinder.newMapBinder(binder(), Integer.class, KitItem.class, NyxHeroBinding.class)
                .addBinding(1)
                .toProvider(PickaxeKitItemProvider.class)
                .in(Singleton.class);

        bind(Abilities.class)
                .annotatedWith(NyxHeroBinding.class)
                .toProvider(NyxAbilitiesProvider.class)
                .in(Singleton.class);

        bind(Kit.class)
                .annotatedWith(NyxHeroBinding.class)
                .toProvider(NyxKitProvider.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, Hero.class)
                .addBinding(HERO_ID)
                .toProvider(NyxHeroProvider.class)
                .in(Singleton.class);
    }
}
