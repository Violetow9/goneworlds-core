package com.goneworlds.core.agora.player;

import com.goneworlds.core.agora.hero.selection.join.HeroSelectionJoinHotbarButtonAdapter;
import com.goneworlds.core.agora.lobbyselector.LobbySelectorHotbarButtonAdapter;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 12/24/24
 */

public class LobbyPlayerModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(LobbyPlayerJoinHotbarAdapter.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(LobbyPlayerEventListener.class)
                .in(Singleton.class);

        MapBinder<Integer, HotbarButtonAdapter> hotbarBinder = MapBinder.newMapBinder(
                binder(),
                Integer.class,
                HotbarButtonAdapter.class,
                LobbyPlayerBinding.class
        );
        hotbarBinder.addBinding(0)
                .to(HeroSelectionJoinHotbarButtonAdapter.class)
                .in(Singleton.class);
        hotbarBinder.addBinding(8)
                .to(LobbySelectorHotbarButtonAdapter.class)
                .in(Singleton.class);
    }
}
