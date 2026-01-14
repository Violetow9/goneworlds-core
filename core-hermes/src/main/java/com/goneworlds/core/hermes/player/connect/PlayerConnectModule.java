package com.goneworlds.core.hermes.player.connect;

import com.goneworlds.core.hermes.listener.ProxyEventListener;
import com.goneworlds.proto.astraeus.player.PlayerServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import io.grpc.Channel;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 12/24/24
 */

public class PlayerConnectModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(PlayerConnectService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Object.class, ProxyEventListener.class)
                .addBinding()
                .to(PlayerConnectEventListener.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public PlayerServiceGrpc.PlayerServiceBlockingStub providePlayerServiceBlockingStub(
            Channel channel
    ) {
        return PlayerServiceGrpc.newBlockingStub(channel)
                .withDeadlineAfter(30, TimeUnit.SECONDS);
    }
}
