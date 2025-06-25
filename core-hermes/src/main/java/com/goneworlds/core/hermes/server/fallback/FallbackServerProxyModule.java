package com.goneworlds.core.hermes.server.fallback;

import com.goneworlds.core.hermes.listener.ProxyEventListener;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 05/01/2025
 */

public class FallbackServerProxyModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(FallbackServerService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Object.class, ProxyEventListener.class)
                .addBinding()
                .to(FallbackServerEventListener.class)
                .in(Singleton.class);
    }
}
