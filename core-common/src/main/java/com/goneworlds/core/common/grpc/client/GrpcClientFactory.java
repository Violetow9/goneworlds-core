package com.goneworlds.core.common.grpc.client;

import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.google.inject.Inject;
import io.grpc.Channel;
import io.grpc.ClientInterceptors;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

/**
 * Created by Violetow9 (Paquito) on 31/07/2023
 */

public class GrpcClientFactory {
    private final GsonSerializationService serializationService;

    @Inject
    public GrpcClientFactory(GsonSerializationService serializationService) {
        this.serializationService = serializationService;
    }

    public @NotNull Channel newChannel(@NotNull GrpcClientConfig clientConfig) {
        ManagedChannelBuilder<?> channelBuilder = ManagedChannelBuilder.forTarget(
                clientConfig.connectionConfig().address()
        );

        if (clientConfig.connectionConfig().usePlainText()) {
            channelBuilder.usePlaintext();
        }

        if (clientConfig.connectionConfig().enableRetry()) {
            channelBuilder.enableRetry();
        }

        String serviceConfig = createServiceConfig(clientConfig.connectionConfig());
        @SuppressWarnings("rawtypes")
        Map serviceConfigMap = this.serializationService.fromString(serviceConfig, Map.class);

        //noinspection unchecked
        channelBuilder.defaultServiceConfig(serviceConfigMap);

        ManagedChannel originalChannel = channelBuilder.build();

        ApiKeyClientInterceptor interceptor = new ApiKeyClientInterceptor(clientConfig.connectionConfig().apiKey());
        return ClientInterceptors.intercept(originalChannel, interceptor);
    }

    private @NotNull String createServiceConfig(
            @NotNull GrpcClientConnectionConfig connectionConfig
    ) {
        return String.format("""
                        {
                          "loadBalancingConfig": [
                            {
                              %s: {}
                            }
                          ],
                          "methodConfig": [
                            {
                              "name": [
                                {
                                  "service": "",
                                  "method": ""
                                }
                              ],
                              "retryPolicy": {
                                "maxAttempts": %d,
                                "initialBackoff": %s,
                                "maxBackoff": %s,
                                "backoffMultiplier": %d,
                                "retryableStatusCodes": %s
                              }
                            }
                          ]
                        }""",
                connectionConfig.loadBalancingPolicy(),
                connectionConfig.retryMaxAttempts(),
                connectionConfig.retryInitialBackoff(),
                connectionConfig.retryMaxBackoff(),
                connectionConfig.retryBackoffMultiplier(),
                this.serializationService.toString(
                        connectionConfig.retryableStatusCodes(),
                        String[].class
                )
        );
    }
}
