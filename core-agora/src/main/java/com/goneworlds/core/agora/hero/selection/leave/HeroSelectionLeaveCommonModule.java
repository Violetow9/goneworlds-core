package com.goneworlds.core.agora.hero.selection.leave;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionLeaveCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HeroSelectionLeaveService.class).to(DefaultHeroSelectionLeaveService.class).in(Singleton.class);

        Multibinder<Listener> listenerBinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerBinder.addBinding().to(HeroSelectionLeaveEventListener.class).in(Singleton.class);
    }
}
