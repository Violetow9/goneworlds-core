package com.goneworlds.core.common.rabbitmq;

import com.google.inject.Inject;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.RecoveryDelayHandler;
import org.jetbrains.annotations.NotNull;

import java.net.URISyntaxException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * Created by Violetow9 on 1/16/25
 */

public class RabbitConnectionFactory {
    private final RabbitConfig rabbitConfig;

    @Inject
    public RabbitConnectionFactory(RabbitConfig rabbitConfig) {
        this.rabbitConfig = rabbitConfig;
    }

    public @NotNull ConnectionFactory createConnectionFactory(@NotNull RabbitConnectionConfig clientConfig) throws URISyntaxException, NoSuchAlgorithmException, KeyManagementException {
        ConnectionFactory connectionFactory = new ConnectionFactory();
        connectionFactory.setUri(this.rabbitConfig.uri());
        connectionFactory.setAutomaticRecoveryEnabled(clientConfig.automaticRecoveryEnabled());
        connectionFactory.setNetworkRecoveryInterval(clientConfig.networkRecoveryInterval());
        connectionFactory.setConnectionTimeout(clientConfig.connectionTimeout());
        connectionFactory.setRecoveryDelayHandler(new RecoveryDelayHandler.ExponentialBackoffDelayHandler());
        connectionFactory.setRequestedHeartbeat(clientConfig.requestedHeartbeat());
        return connectionFactory;
    }
}
