package com.goneworlds.core.hermes.player.join;

import com.goneworlds.core.hermes.listener.ProxyEventListener;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class PlayerServerJoinCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(PlayerServerJoinService.class)
                .to(DefaultPlayerServerJoinService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Object.class, ProxyEventListener.class)
                .addBinding()
                .to(PlayerServerJoinEventListener.class)
                .in(Singleton.class);
    }
}
