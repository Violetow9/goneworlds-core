package com.goneworlds.core.agora.heroselection.ready;

import com.goneworlds.core.agora.heroselection.HeroSelectionBinding;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuOpenHandler;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 10/10/25
 */

public class ReadyModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(AllowLeaderToQueueListener.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), MenuOpenHandler.class, HeroSelectionBinding.class)
                .addBinding()
                .to(ReadyMenuAdapter.class)
                .in(Singleton.class);

        bind(ReadyService.class)
                .in(Singleton.class);
        bind(ReadyMenuButtonAdapter.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    @ReadyBinding
    public MenuButton provideWaitingButton(ReadyMenuButtonAdapter button) {
        return MenuButton.ofAdapter(button);
    }
}
