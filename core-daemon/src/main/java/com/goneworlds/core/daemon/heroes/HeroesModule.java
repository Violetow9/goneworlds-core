package com.goneworlds.core.daemon.heroes;

import com.goneworlds.core.daemon.heroes.amir.AmirHeroModule;
import com.google.inject.AbstractModule;

public class HeroesModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new AmirHeroModule());
    }
}
