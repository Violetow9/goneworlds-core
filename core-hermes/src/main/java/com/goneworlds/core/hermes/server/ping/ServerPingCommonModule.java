package com.goneworlds.core.hermes.server.ping;

import com.goneworlds.core.hermes.listener.ProxyEventListener;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 01/12/2024
 */

public class ServerPingCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder<Object> eventListenerBinder = Multibinder.newSetBinder(binder(), Object.class, ProxyEventListener.class);
        eventListenerBinder.addBinding().to(ServerPingEventListener.class).in(Singleton.class);

        bind(ServerPingService.class).in(Singleton.class);
    }
}
