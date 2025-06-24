package com.goneworlds.core.agora.hero.selection.confirm;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionConfirmCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HeroSelectionConfirmService.class).to(DefaultHeroSelectionConfirmService.class).in(Singleton.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerMultibinder.addBinding().to(HeroSelectionConfirmEventListener.class).in(Singleton.class);
    }
}
