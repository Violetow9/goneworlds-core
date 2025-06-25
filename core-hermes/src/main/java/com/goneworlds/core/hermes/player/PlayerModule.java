package com.goneworlds.core.hermes.player;

import com.goneworlds.core.hermes.player.connect.PlayerConnectModule;
import com.goneworlds.core.hermes.player.disconnect.PlayerDisconnectModule;
import com.goneworlds.core.hermes.player.initialserver.InitialServerModule;
import com.goneworlds.core.hermes.player.join.PlayerServerJoinModule;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 12/24/24
 */

public class PlayerModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new PlayerConnectModule());
        install(new PlayerDisconnectModule());
        install(new InitialServerModule());
        install(new PlayerServerJoinModule());

        bind(PlayerAdapter.class)
                .in(Singleton.class);
    }
}
