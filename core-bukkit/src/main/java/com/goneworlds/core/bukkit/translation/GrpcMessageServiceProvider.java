package com.goneworlds.core.bukkit.translation;

import com.goneworlds.proto.astraeus.translation.message.MessageServiceGrpc;
import com.google.inject.Inject;
import com.google.inject.Provider;
import com.google.inject.Singleton;
import io.grpc.Channel;

import java.util.concurrent.TimeUnit;

@Singleton
public class GrpcMessageServiceProvider implements Provider<MessageServiceGrpc.MessageServiceBlockingStub> {
    private final Channel channel;

    @Inject
    public GrpcMessageServiceProvider(Channel channel) {
        this.channel = channel;
    }

    @Override
    public MessageServiceGrpc.MessageServiceBlockingStub get() {
        return MessageServiceGrpc.newBlockingStub(channel).withDeadlineAfter(30, TimeUnit.SECONDS);
    }
}
