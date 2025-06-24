package com.goneworlds.core.hermes.player.join;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class PlayerServerJoinDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(PlayerServerJoinStrategy.class)
                .to(FakePlayerServerJoinStrategy.class)
                .in(Singleton.class);
    }
}
