package com.goneworlds.core.daemon.heroes.amir;

import com.goneworlds.core.daemon.hero.Hero;
import com.goneworlds.core.daemon.heroes.amir.abilities.AmirHealingTotemKitItemProvider;
import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.kit.KitItem;
import com.goneworlds.core.daemon.kit.PickaxeKitItemProvider;
import com.goneworlds.core.daemon.passive.Passives;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;

public class AmirHeroModule extends AbstractModule {

    @Override
    protected void configure() {
        MapBinder.newMapBinder(binder(), Integer.class, KitItem.class, AmirHeroBinding.class)
                .addBinding(0)
                .toProvider(AmirHealingTotemKitItemProvider.class)
                .in(Singleton.class);
        MapBinder.newMapBinder(binder(), Integer.class, KitItem.class, AmirHeroBinding.class)
                .addBinding(1)
                .toProvider(PickaxeKitItemProvider.class)
                .in(Singleton.class);

        bind(Passives.class)
                .annotatedWith(AmirHeroBinding.class)
                .toProvider(AmirPassivesProvider.class)
                .in(Singleton.class);

        bind(Kit.class)
                .annotatedWith(AmirHeroBinding.class)
                .toProvider(AmirKitProvider.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Hero.class)
                .addBinding()
                .toProvider(AmirHeroProvider.class)
                .in(Singleton.class);
    }
}
