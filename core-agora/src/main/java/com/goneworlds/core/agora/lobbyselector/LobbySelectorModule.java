package com.goneworlds.core.agora.lobbyselector;

import com.goneworlds.core.agora.lobbyselector.add.LobbySelectorEntryAddModule;
import com.goneworlds.core.agora.lobbyselector.join.LobbySelectorJoinModule;
import com.goneworlds.core.agora.lobbyselector.remove.LobbySelectorEntryRemoveModule;
import com.goneworlds.core.agora.lobbyselector.update.LobbySelectorEntryUpdateModule;
import com.goneworlds.core.agora.player.LobbyPlayerBinding;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.goneworlds.core.bukkit.menu.MenuAdapter;
import com.goneworlds.proto.astraeus.server.lobby.selector.LobbySelectorServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import io.grpc.Channel;

/**
 * Created by Violetow9 (Paquito) on 10/05/2024
 */

public class LobbySelectorModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new LobbySelectorEntryAddModule());
        install(new LobbySelectorJoinModule());
        install(new LobbySelectorEntryRemoveModule());
        install(new LobbySelectorEntryUpdateModule());

        bind(LobbySelectorRepository.class)
                .to(InMemoryLobbySelectorRepository.class)
                .in(Singleton.class);

        bind(LobbySelectorMenuOpenHandler.class)
                .in(Singleton.class);
        bind(LobbySelectorMenuTitleProvider.class)
                .in(Singleton.class);

        bind(LobbySelectorHotbarButtonAdapter.class)
                .in(Singleton.class);

        MapBinder<Integer, HotbarButtonAdapter> hotbarBinder = MapBinder.newMapBinder(
                binder(),
                Integer.class,
                HotbarButtonAdapter.class,
                LobbyPlayerBinding.class
        );
        hotbarBinder.addBinding(8)
                .to(LobbySelectorHotbarButtonAdapter.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public LobbySelectorServiceGrpc.LobbySelectorServiceBlockingStub provideLobbySelectorService(
            Channel channel
    ) {
        return LobbySelectorServiceGrpc.newBlockingStub(channel);
    }

    @Provides
    @Singleton
    @LobbySelectorBinding
    public MenuAdapter provideMenuAdapter(
            LobbySelectorMenuTitleProvider titleProvider,
            LobbySelectorMenuOpenHandler openHandler
    ) {
        return MenuAdapter.of(
                titleProvider,
                openHandler,
                player -> {
                }
        );
    }
}
