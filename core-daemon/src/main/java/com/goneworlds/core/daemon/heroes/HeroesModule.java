package com.goneworlds.core.daemon.heroes;

import com.goneworlds.core.daemon.heroes.amir.AmirHeroModule;
import com.goneworlds.core.daemon.heroes.brim.BrimHeroModule;
import com.goneworlds.core.daemon.heroes.mirabelle.MirabelleHeroModule;
import com.goneworlds.core.daemon.heroes.niamh.NiamhHeroModule;
import com.goneworlds.core.daemon.heroes.nyx.NyxHeroModule;
import com.goneworlds.core.daemon.heroes.selene.SeleneHeroModule;
import com.google.inject.AbstractModule;

public class HeroesModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new AmirHeroModule());
        install(new BrimHeroModule());
        install(new MirabelleHeroModule());
        install(new NiamhHeroModule());
        install(new NyxHeroModule());
        install(new SeleneHeroModule());
    }
}
