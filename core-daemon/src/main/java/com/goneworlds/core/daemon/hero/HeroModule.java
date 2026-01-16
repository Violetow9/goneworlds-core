package com.goneworlds.core.daemon.hero;

import com.google.inject.AbstractModule;
import com.google.inject.multibindings.MapBinder;

public class HeroModule extends AbstractModule {

    @Override
    protected void configure() {
        MapBinder.newMapBinder(binder(), String.class, Hero.class);
        bind(HeroRepository.class).to(InMemoryHeroRepository.class);
        bind(HeroService.class);
    }
}
