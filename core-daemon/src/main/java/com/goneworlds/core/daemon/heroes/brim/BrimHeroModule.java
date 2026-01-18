package com.goneworlds.core.daemon.heroes.brim;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.hero.Hero;
import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.kit.KitArmor;
import com.goneworlds.core.daemon.kit.KitItem;
import com.goneworlds.core.daemon.kit.PickaxeKitItemProvider;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

public class BrimHeroModule extends AbstractModule {
    public static final String HERO_ID = "brim";

    @Override
    protected void configure() {
        MapBinder.newMapBinder(binder(), KitArmor.class, KitItem.class, BrimHeroBinding.class);

        MapBinder.newMapBinder(binder(), Integer.class, KitItem.class, BrimHeroBinding.class)
                .addBinding(0)
                .toProvider(BrimChainKitItemProvider.class)
                .in(Singleton.class);
        MapBinder.newMapBinder(binder(), Integer.class, KitItem.class, BrimHeroBinding.class)
                .addBinding(1)
                .toProvider(PickaxeKitItemProvider.class)
                .in(Singleton.class);

        bind(Abilities.class)
                .annotatedWith(BrimHeroBinding.class)
                .toProvider(BrimAbilitiesProvider.class)
                .in(Singleton.class);

        bind(Kit.class)
                .annotatedWith(BrimHeroBinding.class)
                .toProvider(BrimKitProvider.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, Hero.class)
                .addBinding(HERO_ID)
                .toProvider(BrimHeroProvider.class)
                .in(Singleton.class);
    }
}
