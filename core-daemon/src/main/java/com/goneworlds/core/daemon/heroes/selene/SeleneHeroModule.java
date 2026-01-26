package com.goneworlds.core.daemon.heroes.selene;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.hero.Hero;
import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.kit.KitArmor;
import com.goneworlds.core.daemon.kit.KitItem;
import com.goneworlds.core.daemon.kit.PickaxeKitItemProvider;
import com.goneworlds.core.daemon.passive.Passives;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

public class SeleneHeroModule extends AbstractModule {
    public static final String HERO_ID = "selene";

    @Override
    protected void configure() {
        MapBinder.newMapBinder(binder(), KitArmor.class, KitItem.class, SeleneHeroBinding.class);

        MapBinder.newMapBinder(binder(), Integer.class, KitItem.class, SeleneHeroBinding.class)
                .addBinding(0)
                .toProvider(SeleneHammerKitItemProvider.class)
                .in(Singleton.class);
        MapBinder.newMapBinder(binder(), Integer.class, KitItem.class, SeleneHeroBinding.class)
                .addBinding(1)
                .toProvider(PickaxeKitItemProvider.class)
                .in(Singleton.class);

        bind(Passives.class)
                .annotatedWith(SeleneHeroBinding.class)
                .toProvider(SelenePassivesProvider.class)
                .in(Singleton.class);

        bind(Abilities.class)
                .annotatedWith(SeleneHeroBinding.class)
                .toProvider(SeleneAbilitiesProvider.class)
                .in(Singleton.class);

        bind(Kit.class)
                .annotatedWith(SeleneHeroBinding.class)
                .toProvider(SeleneKitProvider.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, Hero.class)
                .addBinding(HERO_ID)
                .toProvider(SeleneHeroProvider.class)
                .in(Singleton.class);
    }
}
