package com.goneworlds.core.agora.hero.selection.select.secondary;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class SelectSecondaryHeroCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(SelectSecondaryHeroService.class).to(DefaultSelectSecondaryHeroService.class).in(Singleton.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerMultibinder.addBinding().to(SelectSecondaryHeroEventListener.class).in(Singleton.class);
    }
}
