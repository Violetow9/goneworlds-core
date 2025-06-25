package com.goneworlds.core.hermes.player.initialserver;

import com.goneworlds.core.hermes.listener.ProxyEventListener;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 12/24/24
 */

public class InitialServerModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(InitialServerMapper.class)
                .in(Singleton.class);

        bind(InitialServerService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Object.class, ProxyEventListener.class)
                .addBinding()
                .to(InitialServerEventListener.class)
                .in(Singleton.class);
    }
}
