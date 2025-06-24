package com.goneworlds.core.hermes.player.connect;

import com.goneworlds.core.hermes.listener.ProxyEventListener;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 12/24/24
 */

public class PlayerConnectCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder<Object> eventListeners = Multibinder.newSetBinder(binder(), Object.class, ProxyEventListener.class);
        eventListeners.addBinding().to(PlayerConnectEventListener.class).in(Singleton.class);
    }
}
