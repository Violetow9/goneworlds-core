package com.goneworlds.core.bukkit.friend;

import com.goneworlds.proto.astraeus.player.friend.FriendServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import io.grpc.Channel;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 08/01/2026
 */

public class FriendProductionModule extends AbstractModule {

    @Override
    protected void configure() {

    }

    @Provides
    @Singleton
    public FriendServiceGrpc.FriendServiceBlockingStub provideFriendServiceStub(
            Channel channel
    ) {
        return FriendServiceGrpc.newBlockingStub(channel)
                .withDeadlineAfter(30, TimeUnit.SECONDS);
    }
}
