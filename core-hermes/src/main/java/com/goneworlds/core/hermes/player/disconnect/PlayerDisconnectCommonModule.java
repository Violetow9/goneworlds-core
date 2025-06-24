package com.goneworlds.core.hermes.player.disconnect;

import com.goneworlds.core.hermes.listener.ProxyEventListener;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 12/24/24
 */

public class PlayerDisconnectCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(PlayerDisconnectService.class)
                .to(DefaultPlayerDisconnectService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Object.class, ProxyEventListener.class)
                .addBinding()
                .to(PlayerDisconnectEventListener.class)
                .in(Singleton.class);
    }
}
