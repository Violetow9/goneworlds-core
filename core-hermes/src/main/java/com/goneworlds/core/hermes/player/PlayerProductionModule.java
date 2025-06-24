package com.goneworlds.core.hermes.player;

import com.goneworlds.core.hermes.player.connect.PlayerConnectProductionModule;
import com.goneworlds.core.hermes.player.disconnect.PlayerDisconnectProductionModule;
import com.goneworlds.core.hermes.player.initialserver.InitialServerProductionModule;
import com.goneworlds.core.hermes.player.join.PlayerServerJoinProductionModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 12/24/24
 */

public class PlayerProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new PlayerConnectProductionModule());
        install(new PlayerDisconnectProductionModule());
        install(new InitialServerProductionModule());
        install(new PlayerServerJoinProductionModule());
    }
}
