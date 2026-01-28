package com.goneworlds.core.common.rabbitmq.consumer;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * Created by Violetow9 on 16/01/2025
 */

@Singleton
public class LogRabbitMessageConsumerTask implements PostLoadTask {
    private static final Logger LOGGER = LoggerFactory.getLogger(LogRabbitMessageConsumerTask.class);

    private final Map<String, RabbitMessageConsumer> handlerMap;

    @Inject
    public LogRabbitMessageConsumerTask(Map<String, RabbitMessageConsumer> handlerMap) {
        this.handlerMap = handlerMap;
    }

    @Override
    public void run() {
        this.handlerMap.forEach((route, rabbitMessageConsumer) ->
                LOGGER.info(
                        "Rabbit message consumer for route: {} bind to {}",
                        route,
                        rabbitMessageConsumer.getClass().getSimpleName()
                )
        );
    }
}
