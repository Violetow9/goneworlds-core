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
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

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
    public RabbitThreadFactory provideThreadFactory() {
        return new RabbitThreadFactory("Gone-RabbitMQ-Publisher");
    }

    @Provides
    @Singleton
    @RabbitPublisherBinding
    public ThreadPoolExecutor provideThreadPoolExecutor(RabbitConfig rabbitConfig,
                                                        @RabbitPublisherBinding RabbitThreadFactory rabbitThreadFactory) {
        RabbitThreadingConfig threadingConfig = rabbitConfig.publisherClientConfig().threadingConfig();
        return new ThreadPoolExecutor(
                threadingConfig.corePoolSize(),
                threadingConfig.maximumPoolSize(),
                threadingConfig.keepAliveTime(),
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(threadingConfig.workQueueSize()),
                rabbitThreadFactory,
                new ThreadPoolExecutor.CallerRunsPolicy()
        );
    }

    @Provides
    @Singleton
    @RabbitPublisherBinding
    public ConnectionFactory provideConnectionFactory(RabbitConfig rabbitConfig,
                                                      RabbitConnectionFactory rabbitConnectionFactory) throws URISyntaxException, NoSuchAlgorithmException, KeyManagementException {
        return rabbitConnectionFactory.createConnectionFactory(rabbitConfig.publisherClientConfig().connectionConfig());
    }

    @Provides
    @Singleton
    @RabbitPublisherBinding
    public RabbitChannelPool provideChannelPool(RabbitConfig rabbitConfig,
                                                @RabbitPublisherBinding RabbitChannelHandler rabbitChannelHandler,
                                                @RabbitPublisherBinding ThreadPoolExecutor threadPoolExecutor) {
        int poolSize = rabbitConfig.publisherClientConfig().connectionConfig().maxChannelPoolSize();
        return new BlockingQueueRabbitChannelPool(rabbitChannelHandler, threadPoolExecutor, poolSize, new ArrayBlockingQueue<>(poolSize));
    }

    @Provides
    @Singleton
    @RabbitPublisherBinding
    public RabbitConnection provideConnection(@ServerId String serverId,
                                              @RabbitPublisherBinding ConnectionFactory connectionFactory,
                                              @RabbitPublisherBinding RabbitChannelPool rabbitChannelPool,
                                              @RabbitPublisherBinding RabbitChannelHandler rabbitChannelHandler) {
        return new RabbitConnection(serverId + "publisher", connectionFactory, rabbitChannelPool, rabbitChannelHandler);
    }

    @ProvidesIntoSet
    @Singleton
    public PostLoadTask provideConnectionInitializePostLoadTask(@RabbitPublisherBinding RabbitConnection connection) {
        return new RabbitConnectInitializeTask(connection);
    }

    @ProvidesIntoSet
    @Singleton
    public ShutdownHook provideRabbitPoolShutdownHook(@RabbitPublisherBinding RabbitChannelPool rabbitChannelPool) {
        return new RabbitChannelPoolShutdownHook(rabbitChannelPool);
    }
}
