package com.goneworlds.core.bukkit.player;

import com.goneworlds.proto.player.PlayerServiceGrpc;
import com.google.inject.Inject;
import com.google.inject.Provider;
import io.grpc.Channel;

import java.util.concurrent.TimeUnit;

public class GrpcPlayerServiceProvider implements Provider<PlayerServiceGrpc.PlayerServiceBlockingStub> {
    private final Channel channel;

    @Inject
    public GrpcPlayerServiceProvider(Channel channel) {
        this.channel = channel;
    }

    @Override
    public PlayerServiceGrpc.PlayerServiceBlockingStub get() {
        return PlayerServiceGrpc.newBlockingStub(this.channel)
                .withDeadlineAfter(30, TimeUnit.SECONDS);
    }
}
