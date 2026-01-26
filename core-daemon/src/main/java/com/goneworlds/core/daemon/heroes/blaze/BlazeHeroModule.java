package com.goneworlds.core.daemon.heroes.blaze;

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

public class BlazeHeroModule extends AbstractModule {
    public static final String HERO_ID = "amir";

    @Override
    protected void configure() {
        MapBinder.newMapBinder(binder(), KitArmor.class, KitItem.class, BlazeHeroBinding.class);

        MapBinder.newMapBinder(binder(), Integer.class, KitItem.class, BlazeHeroBinding.class)
                .addBinding(0)
                .toProvider(BlazeTotemKitItemProvider.class)
                .in(Singleton.class);
        MapBinder.newMapBinder(binder(), Integer.class, KitItem.class, BlazeHeroBinding.class)
                .addBinding(1)
                .toProvider(PickaxeKitItemProvider.class)
                .in(Singleton.class);

        bind(Passives.class)
                .annotatedWith(BlazeHeroBinding.class)
                .toProvider(BlazePassivesProvider.class)
                .in(Singleton.class);

        bind(Abilities.class)
                .annotatedWith(BlazeHeroBinding.class)
                .toProvider(BlazeAbilitiesProvider.class)
                .in(Singleton.class);

        bind(Kit.class)
                .annotatedWith(BlazeHeroBinding.class)
                .toProvider(BlazeKitProvider.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, Hero.class)
                .addBinding(HERO_ID)
                .toProvider(BlazeHeroProvider.class)
                .in(Singleton.class);
    }
}
