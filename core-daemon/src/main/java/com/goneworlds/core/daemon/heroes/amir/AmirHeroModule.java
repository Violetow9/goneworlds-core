package com.goneworlds.core.daemon.heroes.amir;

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

public class AmirHeroModule extends AbstractModule {
    public static final String HERO_ID = "32c3dcef-e467-4cb4-ac92-bd6c85a6ca98";

    @Override
    protected void configure() {
        MapBinder.newMapBinder(binder(), KitArmor.class, KitItem.class, AmirHeroBinding.class);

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

        bind(Abilities.class)
                .annotatedWith(AmirHeroBinding.class)
                .toProvider(AmirAbilitiesProvider.class)
                .in(Singleton.class);

        bind(Kit.class)
                .annotatedWith(AmirHeroBinding.class)
                .toProvider(AmirKitProvider.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, Hero.class)
                .addBinding(HERO_ID)
                .toProvider(AmirHeroProvider.class)
                .in(Singleton.class);
    }
}
