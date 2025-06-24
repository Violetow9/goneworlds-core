package com.goneworlds.core.hermes.player.connect;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 12/24/24
 */

public class PlayerConnectDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(PlayerConnectService.class)
                .to(AllowedPlayerConnectService.class)
                .in(Singleton.class);
    }
}
