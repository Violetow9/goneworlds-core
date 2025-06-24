package com.goneworlds.core.hermes.player.connect;

import com.goneworlds.proto.astraeus.player.PlayerServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import io.grpc.Channel;

/**
 * Created by Violetow9 on 12/24/24
 */

public class PlayerConnectProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(PlayerConnectService.class)
                .to(AstraeusPlayerConnectService.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public PlayerServiceGrpc.PlayerServiceBlockingStub providePlayerServiceBlockingStub(Channel channel) {
        return PlayerServiceGrpc.newBlockingStub(channel);
    }
}
