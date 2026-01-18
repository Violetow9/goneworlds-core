package com.goneworlds.core.daemon.heroes.mirabelle;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.hero.Hero;
import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.kit.KitArmor;
import com.goneworlds.core.daemon.kit.KitItem;
import com.goneworlds.core.daemon.kit.PickaxeKitItemProvider;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

public class MirabelleHeroModule extends AbstractModule {
    public static final String HERO_ID = "mirabelle";

    @Override
    protected void configure() {
        MapBinder.newMapBinder(binder(), KitArmor.class, KitItem.class, MirabelleHeroBinding.class);

        MapBinder.newMapBinder(binder(), Integer.class, KitItem.class, MirabelleHeroBinding.class)
                .addBinding(0)
                .toProvider(MirabelleJukeKitItemProvider.class)
                .in(Singleton.class);
        MapBinder.newMapBinder(binder(), Integer.class, KitItem.class, MirabelleHeroBinding.class)
                .addBinding(1)
                .toProvider(PickaxeKitItemProvider.class)
                .in(Singleton.class);

        bind(Abilities.class)
                .annotatedWith(MirabelleHeroBinding.class)
                .toProvider(MirabelleAbilitiesProvider.class)
                .in(Singleton.class);

        bind(Kit.class)
                .annotatedWith(MirabelleHeroBinding.class)
                .toProvider(MirabelleKitProvider.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, Hero.class)
                .addBinding(HERO_ID)
                .toProvider(MirabelleHeroProvider.class)
                .in(Singleton.class);
    }
}
