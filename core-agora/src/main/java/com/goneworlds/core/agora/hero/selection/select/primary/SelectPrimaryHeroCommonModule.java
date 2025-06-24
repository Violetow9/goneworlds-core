package com.goneworlds.core.agora.hero.selection.select.primary;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class SelectPrimaryHeroCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(SelectPrimaryHeroService.class).to(DefaultSelectPrimaryHeroService.class).in(Singleton.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerMultibinder.addBinding().to(SelectPrimaryHeroEventListener.class).in(Singleton.class);
    }
}
