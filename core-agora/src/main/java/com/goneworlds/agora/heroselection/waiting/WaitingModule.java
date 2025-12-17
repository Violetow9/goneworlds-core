package com.goneworlds.agora.heroselection.waiting;

import com.goneworlds.agora.heroselection.HeroSelectionBinding;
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

public class WaitingModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(WaitingMessage.class);
        bind(WaitingMenuButtonAdapter.class);

        Multibinder.newSetBinder(binder(), MenuOpenHandler.class, HeroSelectionBinding.class)
                .addBinding()
                .to(WaitingMenuAdapter.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(WaitingEventListener.class);
    }

    @Provides
    @Singleton
    @WaitingBinding
    public MenuButton provideWaitingButton(WaitingMenuButtonAdapter button) {
        return MenuButton.ofAdapter(button);
    }
}
