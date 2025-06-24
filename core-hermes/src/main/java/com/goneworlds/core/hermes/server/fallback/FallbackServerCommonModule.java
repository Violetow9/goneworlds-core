package com.goneworlds.core.hermes.server.fallback;

import com.goneworlds.core.hermes.listener.ProxyEventListener;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 05/01/2025
 */

public class FallbackServerCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder<Object> eventListenerBinder = Multibinder.newSetBinder(binder(), Object.class, ProxyEventListener.class);
        eventListenerBinder.addBinding().to(FallbackServerEventListener.class).in(Singleton.class);
    }
}
