package com.goneworlds.core.common.rabbitmq;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

/**
 * Created by Violetow9 on 1/15/25
 */

@RequiredArgsConstructor
public class RabbitConnectInitializeTask implements PostLoadTask {
    private final RabbitConnection rabbitConnection;

    @Override
    public void run() {
        try {
            this.rabbitConnection.initializeConnectionAndPool();
        } catch (IOException | TimeoutException e) {
            throw new IllegalStateException(e);
        }
    }
}
