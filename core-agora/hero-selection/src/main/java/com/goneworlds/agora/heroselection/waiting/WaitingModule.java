package com.goneworlds.agora.heroselection.waiting;

import com.goneworlds.agora.heroselection.HeroSelectionBinding;
import com.goneworlds.core.bukkit.api.menu.MenuButton;
import com.goneworlds.core.bukkit.api.menu.MenuOpenHandler;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 10/10/25
 */

public class WaitingModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(WaitingMessage.class)
                .in(Singleton.class);
        bind(WaitingMenuButtonAdapter.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), MenuOpenHandler.class, HeroSelectionBinding.class)
                .addBinding()
                .to(WaitingMenuAdapter.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    @WaitingBinding
    public MenuButton provideWaitingButton(WaitingMenuButtonAdapter button) {
        return MenuButton.ofAdapter(button);
    }
}
