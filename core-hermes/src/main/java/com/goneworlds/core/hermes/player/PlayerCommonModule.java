package com.goneworlds.core.hermes.player;

import com.goneworlds.core.hermes.player.connect.PlayerConnectCommonModule;
import com.goneworlds.core.hermes.player.disconnect.PlayerDisconnectCommonModule;
import com.goneworlds.core.hermes.player.initialserver.InitialServerCommonModule;
import com.goneworlds.core.hermes.player.join.PlayerServerJoinCommonModule;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 12/24/24
 */

public class PlayerCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new PlayerConnectCommonModule());
        install(new InitialServerCommonModule());
        install(new PlayerDisconnectCommonModule());
        install(new PlayerServerJoinCommonModule());

        bind(PlayerAdapter.class)
                .in(Singleton.class);
    }
}
