package com.goneworlds.core.hermes.player.disconnect;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 12/24/24
 */

public class PlayerDisconnectProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(PlayerDisconnectStrategy.class)
                .to(AstraeusPlayerDisconnectStrategy.class)
                .in(Singleton.class);
    }
}
