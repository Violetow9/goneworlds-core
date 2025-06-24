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
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 1/15/25
 */

public class RabbitConsumerModule extends AbstractModule {

    @Override
    protected void configure() {
        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        bind(CancelCallback.class).to(RabbitCancelCallback.class).in(Singleton.class);
        bind(IncomingMessageController.class).in(Singleton.class);

        Multibinder<PostLoadTask> postLoadTaskMultibinder = Multibinder.newSetBinder(binder(), PostLoadTask.class);
        postLoadTaskMultibinder.addBinding().to(LogRabbitMessageConsumerTask.class).in(Singleton.class);
    }

    @Provides
    @Singleton
    @RabbitConsumerBinding
    public RabbitThreadFactory provideThreadFactory() {
        return new RabbitThreadFactory("Gone-RabbitMQ-Consumer");
    }

    @Provides
    @Singleton
    @RabbitConsumerBinding
    public ThreadPoolExecutor provideThreadPoolExecutor(RabbitConfig rabbitConfig,
                                                        @RabbitConsumerBinding RabbitThreadFactory rabbitThreadFactory) {
        RabbitThreadingConfig threadingConfig = rabbitConfig.consumerClientConfig().threadingConfig();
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
    @RabbitConsumerBinding
    public ConnectionFactory provideConnectionFactory(RabbitConfig rabbitConfig,
                                                      RabbitConnectionFactory rabbitConnectionFactory) throws URISyntaxException, NoSuchAlgorithmException, KeyManagementException {
        return rabbitConnectionFactory.createConnectionFactory(rabbitConfig.consumerClientConfig().connectionConfig());
    }

    @Provides
    @Singleton
    @RabbitConsumerBinding
    public RabbitChannelPool provideChannelPool(RabbitConfig rabbitConfig,
                                                @RabbitConsumerBinding RabbitChannelHandler rabbitChannelHandler,
                                                @RabbitConsumerBinding ThreadPoolExecutor threadPoolExecutor) {
        return new BlockingQueueRabbitChannelPool(
                rabbitChannelHandler,
                threadPoolExecutor,
                rabbitConfig.consumerClientConfig().connectionConfig().maxChannelPoolSize(),
                new ArrayBlockingQueue<>(rabbitConfig.consumerClientConfig().connectionConfig().maxChannelPoolSize())
        );
    }

    @Provides
    @Singleton
    @RabbitConsumerBinding
    public RabbitConnection provideConnection(@ServerId String serverId,
                                              @RabbitConsumerBinding ConnectionFactory connectionFactory,
                                              @RabbitConsumerBinding RabbitChannelPool rabbitChannelPool,
                                              @RabbitConsumerBinding RabbitChannelHandler rabbitChannelHandler) {
        return new RabbitConnection(serverId + "-consumer", connectionFactory, rabbitChannelPool, rabbitChannelHandler);
    }

    @ProvidesIntoSet
    @Singleton
    public PostLoadTask provideConnectionInitializePostLoadTask(@RabbitConsumerBinding RabbitConnection connection) {
        return new RabbitConnectInitializeTask(connection);
    }

    @ProvidesIntoSet
    @Singleton
    public ShutdownHook provideRabbitPoolShutdownHook(@RabbitConsumerBinding RabbitChannelPool rabbitChannelPool) {
        return new RabbitChannelPoolShutdownHook(rabbitChannelPool);
    }
}
