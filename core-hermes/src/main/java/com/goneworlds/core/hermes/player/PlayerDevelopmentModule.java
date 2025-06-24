package com.goneworlds.core.hermes.player;

import com.goneworlds.core.hermes.player.connect.PlayerConnectDevelopmentModule;
import com.goneworlds.core.hermes.player.disconnect.PlayerDisconnectDevelopmentModule;
import com.goneworlds.core.hermes.player.initialserver.InitialServerDevelopmentModule;
import com.goneworlds.core.hermes.player.join.PlayerServerJoinDevelopmentModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 12/24/24
 */

public class PlayerDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new PlayerConnectDevelopmentModule());
        install(new PlayerDisconnectDevelopmentModule());
        install(new InitialServerDevelopmentModule());
        install(new PlayerServerJoinDevelopmentModule());
    }
}
