package com.goneworlds.core.common.grpc;

import com.google.inject.Inject;
import com.google.inject.Provider;
import io.grpc.Channel;
import io.grpc.stub.AbstractBlockingStub;

public class GrpcProvider<T extends AbstractBlockingStub<?>> implements Provider<T> {
    private final Channel channel;

    @Inject
    public GrpcProvider(Channel channel) {
        this.channel = channel;
    }

    @Override
    public T get() {
        return null;
    }
}
