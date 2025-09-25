package com.goneworlds.core.bukkit.menu;

import com.goneworlds.core.bukkit.api.menu.MenuService;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 (Paquito) on 26/05/2024
 */

public class MenuModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(BukkitInventoryFactory.class)
                .in(Singleton.class);

        bind(MenuRepository.class)
                .to(InMemoryMenuRepository.class)
                .in(Singleton.class);

        bind(MenuSlotConverter.class)
                .toInstance(new MenuSlotConverter(9));

        bind(MenuButtonService.class)
                .in(Singleton.class);
        bind(MenuCloseService.class)
                .in(Singleton.class);
        
        bind(MenuService.class)
                .to(DefaultMenuService.class)
                .in(Singleton.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(
                binder(),
                Listener.class
        );
        listenerMultibinder.addBinding()
                .to(MenuButtonEventListener.class)
                .in(Singleton.class);
        listenerMultibinder.addBinding()
                .to(MenuCloseEventListener.class)
                .in(Singleton.class);
    }
}
