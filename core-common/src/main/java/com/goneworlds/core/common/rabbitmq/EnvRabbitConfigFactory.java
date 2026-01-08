package com.goneworlds.core.common.rabbitmq;

import com.google.common.base.Preconditions;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 16/01/2025
 */

@Singleton
public class EnvRabbitConfigFactory implements RabbitConfigFactory {

    @Override
    public @NotNull RabbitConfig createConfig() {
        String appId = System.getenv("RABBITMQ_APP_ID");
        Preconditions.checkNotNull(appId, "RABBITMQ_APP_ID is required");

        String uri = System.getenv("RABBITMQ_URI");
        Preconditions.checkNotNull(uri, "RABBITMQ_URI is required");

        RabbitClientConfig consumerClientConfig = createConsumerClientConfig();
        RabbitClientConfig publisherClientConfig = createPublisherClientConfig();
        return new RabbitConfig(appId, uri, consumerClientConfig, publisherClientConfig);
    }

    private @NotNull RabbitClientConfig createConsumerClientConfig() {
        boolean automaticRecoveryEnabled = Boolean.parseBoolean(System.getenv("RABBITMQ_CONSUMER_CONNECTION_AUTOMATIC_RECOVERY_ENABLED"));
        int networkRecoveryInterval = Integer.parseInt(System.getenv("RABBITMQ_CONSUMER_CONNECTION_NETWORK_RECOVERY_INTERVAL"));
        int connectionTimeout = Integer.parseInt(System.getenv("RABBITMQ_CONSUMER_CONNECTION_TIMEOUT"));
        int requestedHeartbeat = Integer.parseInt(System.getenv("RABBITMQ_CONSUMER_CONNECTION_REQUESTED_HEARTBEAT"));
        int maxPoolSize = Integer.parseInt(System.getenv("RABBITMQ_CONSUMER_CONNECTION_MAX_CHANNEL_POOL_SIZE"));

        return new RabbitClientConfig(
                automaticRecoveryEnabled,
                networkRecoveryInterval,
                connectionTimeout,
                requestedHeartbeat,
                maxPoolSize
        );
    }

    private @NotNull RabbitClientConfig createPublisherClientConfig() {
        boolean automaticRecoveryEnabled = Boolean.parseBoolean(System.getenv("RABBITMQ_PUBLISHER_CONNECTION_AUTOMATIC_RECOVERY_ENABLED"));
        int networkRecoveryInterval = Integer.parseInt(System.getenv("RABBITMQ_PUBLISHER_CONNECTION_NETWORK_RECOVERY_INTERVAL"));
        int connectionTimeout = Integer.parseInt(System.getenv("RABBITMQ_PUBLISHER_CONNECTION_TIMEOUT"));
        int requestedHeartbeat = Integer.parseInt(System.getenv("RABBITMQ_PUBLISHER_CONNECTION_REQUESTED_HEARTBEAT"));
        int maxPoolSize = Integer.parseInt(System.getenv("RABBITMQ_PUBLISHER_CONNECTION_MAX_CHANNEL_POOL_SIZE"));

        return new RabbitClientConfig(
                automaticRecoveryEnabled,
                networkRecoveryInterval,
                connectionTimeout,
                requestedHeartbeat,
                maxPoolSize
        );
    }
}
