package com.goneworlds.core.common.grpc;

import com.goneworlds.core.common.shutdownhook.ShutdownHook;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import io.grpc.ManagedChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

@Singleton
public class GrpcShutdownHook implements ShutdownHook {
    private static final Logger LOGGER = LoggerFactory.getLogger(GrpcShutdownHook.class);

    private final ManagedChannel channel;

    @Inject
    public GrpcShutdownHook(ManagedChannel channel) {
        this.channel = channel;
    }

    @Override
    public void run() {
        try {
            LOGGER.info("Shutting down gRPC channel...");
            this.channel.shutdown();
            LOGGER.info("Waiting for gRPC channel to terminate...");
            this.channel.awaitTermination(10, TimeUnit.SECONDS);
            LOGGER.info("gRPC channel terminated.");
        } catch (InterruptedException e) {
            LOGGER.warn("Interrupted while waiting for gRPC channel to terminate.", e);
            Thread.currentThread().interrupt();
        }
    }
}
