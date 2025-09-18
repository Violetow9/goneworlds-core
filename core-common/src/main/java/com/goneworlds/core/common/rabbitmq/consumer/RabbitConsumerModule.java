package com.goneworlds.core.common.rabbitmq.consumer;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.common.rabbitmq.*;
import com.goneworlds.core.common.server.ServerId;
import com.goneworlds.core.common.shutdownhook.ShutdownHook;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;
import com.rabbitmq.client.CancelCallback;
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

public class RabbitConsumerModule extends AbstractModule {

    @Override
    protected void configure() {
        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);

        bind(CancelCallback.class)
                .to(RabbitCancelCallback.class)
                .in(Singleton.class);

        bind(IncomingMessageController.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), PostLoadTask.class)
                .addBinding()
                .to(LogRabbitMessageConsumerTask.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    @RabbitConsumerBinding
    public ThreadFactory provideGrpcThreadFactory() {
        return Thread.ofVirtual().name("core-rabbitmq-consumer-virtual", 0).factory();
    }

    @Provides
    @Singleton
    @RabbitConsumerBinding
    public ExecutorService provideExecutorService(@RabbitConsumerBinding ThreadFactory threadFactory) {
        return Executors.newThreadPerTaskExecutor(threadFactory);
    }

    @Provides
    @Singleton
    @RabbitConsumerBinding
    public ConnectionFactory provideConnectionFactory(
            RabbitConfig rabbitConfig,
            RabbitConnectionFactory rabbitConnectionFactory
    ) throws URISyntaxException, NoSuchAlgorithmException, KeyManagementException {
        return rabbitConnectionFactory.createConnectionFactory(rabbitConfig.consumerClientConfig());
    }

    @Provides
    @Singleton
    @RabbitConsumerBinding
    public RabbitChannelPool provideChannelPool(
            RabbitConfig rabbitConfig,
            @RabbitConsumerBinding RabbitChannelHandler rabbitChannelHandler,
            @RabbitConsumerBinding ExecutorService executorService
    ) {
        return new BlockingQueueRabbitChannelPool(
                rabbitChannelHandler,
                executorService,
                rabbitConfig.consumerClientConfig().maxChannelPoolSize(),
                new ArrayBlockingQueue<>(rabbitConfig
                        .consumerClientConfig()
                        .maxChannelPoolSize()
                )
        );
    }

    @Provides
    @Singleton
    @RabbitConsumerBinding
    public RabbitConnection provideConnection(
            @ServerId String serverId,
            @RabbitConsumerBinding ConnectionFactory connectionFactory,
            @RabbitConsumerBinding RabbitChannelPool rabbitChannelPool,
            @RabbitConsumerBinding RabbitChannelHandler rabbitChannelHandler
    ) {
        return new RabbitConnection(
                serverId + "-consumer",
                connectionFactory,
                rabbitChannelPool,
                rabbitChannelHandler
        );
    }

    @ProvidesIntoSet
    @Singleton
    public PostLoadTask provideConnectionInitializePostLoadTask(
            @RabbitConsumerBinding RabbitConnection connection
    ) {
        return new RabbitConnectInitializeTask(connection);
    }

    @ProvidesIntoSet
    @Singleton
    public ShutdownHook provideRabbitPoolShutdownHook(
            @RabbitConsumerBinding RabbitChannelPool rabbitChannelPool
    ) {
        return new RabbitChannelPoolShutdownHook(rabbitChannelPool);
    }
}
