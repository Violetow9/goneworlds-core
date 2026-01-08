package com.goneworlds.core.common.rabbitmq;

import com.google.inject.Singleton;
import com.rabbitmq.client.CancelCallback;

import java.io.IOException;

/**
 * Created by Violetow9 on 1/16/25
 */

@Singleton
public class RabbitCancelCallback implements CancelCallback {

    @Override
    public void handle(String consumerTag) throws IOException {
        // Do nothing
    }
}
