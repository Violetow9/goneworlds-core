package com.goneworlds.core.common.rabbitmq.publisher;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.common.rabbitmq.*;
import com.goneworlds.core.common.server.ServerId;
import com.goneworlds.core.common.shutdownhook.ShutdownHook;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.ProvidesIntoSet;
import com.rabbitmq.client.ConnectionFactory;

import java.net.URISyntaxException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/**
 * Created by Violetow9 on 1/15/25
 */

public class RabbitPublisherModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(RabbitPublisher.class)
                .to(ChannelPoolBasedRabbitPublisher.class)
                .in(Singleton.class);

        bind(AstraeusRabbitPublisher.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    @RabbitPublisherBinding
    public ThreadFactory provideGrpcThreadFactory() {
        return Thread.ofVirtual().name("core-rabbitmq-publisher-virtual", 0).factory();
    }

    @Provides
    @Singleton
    @RabbitPublisherBinding
    public ExecutorService provideExecutorService(@RabbitPublisherBinding ThreadFactory threadFactory) {
        return Executors.newThreadPerTaskExecutor(threadFactory);
    }

    @Provides
    @Singleton
    @RabbitPublisherBinding
    public ConnectionFactory provideConnectionFactory(
            RabbitConfig rabbitConfig,
            RabbitConnectionFactory rabbitConnectionFactory
    ) throws URISyntaxException, NoSuchAlgorithmException, KeyManagementException {
        return rabbitConnectionFactory.createConnectionFactory(rabbitConfig.publisherClientConfig());
    }

    @Provides
    @Singleton
    @RabbitPublisherBinding
    public RabbitChannelPool provideChannelPool(
            RabbitConfig rabbitConfig,
            @RabbitPublisherBinding RabbitChannelHandler rabbitChannelHandler,
            @RabbitPublisherBinding ExecutorService executorService
    ) {
        int poolSize = rabbitConfig.publisherClientConfig().maxChannelPoolSize();
        return new BlockingQueueRabbitChannelPool(
                rabbitChannelHandler,
                executorService,
                poolSize,
                new ArrayBlockingQueue<>(poolSize)
        );
    }

    @Provides
    @Singleton
    @RabbitPublisherBinding
    public RabbitConnection provideConnection(
            @ServerId String serverId,
            @RabbitPublisherBinding ConnectionFactory connectionFactory,
            @RabbitPublisherBinding RabbitChannelPool rabbitChannelPool,
            @RabbitPublisherBinding RabbitChannelHandler rabbitChannelHandler
    ) {
        return new RabbitConnection(
                serverId + "publisher",
                connectionFactory,
                rabbitChannelPool,
                rabbitChannelHandler
        );
    }

    @ProvidesIntoSet
    @Singleton
    public PostLoadTask provideConnectionInitializePostLoadTask(
            @RabbitPublisherBinding RabbitConnection connection
    ) {
        return new RabbitConnectInitializeTask(connection);
    }

    @ProvidesIntoSet
    @Singleton
    public ShutdownHook provideRabbitPoolShutdownHook(
            @RabbitPublisherBinding RabbitChannelPool rabbitChannelPool
    ) {
        return new RabbitChannelPoolShutdownHook(rabbitChannelPool);
    }
}
