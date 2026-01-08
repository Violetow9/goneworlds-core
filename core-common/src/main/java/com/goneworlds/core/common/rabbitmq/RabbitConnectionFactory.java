package com.goneworlds.core.common.rabbitmq;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.RecoveryDelayHandler;
import org.jetbrains.annotations.NotNull;

import java.net.URISyntaxException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * Created by Violetow9 on 1/16/25
 */

@Singleton
public class RabbitConnectionFactory {
    private final RabbitConfig rabbitConfig;

    @Inject
    public RabbitConnectionFactory(RabbitConfig rabbitConfig) {
        this.rabbitConfig = rabbitConfig;
    }

    public @NotNull ConnectionFactory createConnectionFactory(
            @NotNull RabbitClientConfig config
    ) throws URISyntaxException, NoSuchAlgorithmException, KeyManagementException {
        ConnectionFactory connectionFactory = new ConnectionFactory();
        connectionFactory.setUri(this.rabbitConfig.uri());
        connectionFactory.setAutomaticRecoveryEnabled(config.automaticRecoveryEnabled());
        connectionFactory.setNetworkRecoveryInterval(config.networkRecoveryInterval());
        connectionFactory.setConnectionTimeout(config.connectionTimeout());
        connectionFactory.setRecoveryDelayHandler(new RecoveryDelayHandler.ExponentialBackoffDelayHandler());
        connectionFactory.setRequestedHeartbeat(config.requestedHeartbeat());
        return connectionFactory;
    }
}
