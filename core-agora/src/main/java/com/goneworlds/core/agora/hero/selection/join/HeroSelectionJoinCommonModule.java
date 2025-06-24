package com.goneworlds.core.agora.hero.selection.join;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionJoinCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HeroSelectionJoinService.class).to(DefaultHeroSelectionJoinService.class).in(Singleton.class);

        Multibinder<Listener> listenerBinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerBinder.addBinding().to(HeroSelectionJoinEventListener.class).in(Singleton.class);
        listenerBinder.addBinding().to(OpenHeroSelectionMenuEventListener.class).in(Singleton.class);
    }
}
