package com.goneworlds.core.common.grpc;

import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import io.grpc.Channel;
import io.grpc.ClientInterceptors;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

/**
 * Created by Violetow9 (Paquito) on 31/07/2023
 */

@Singleton
public class GrpcFactory {
    private final GsonSerializationService serializationService;

    @Inject
    public GrpcFactory(GsonSerializationService serializationService) {
        this.serializationService = serializationService;
    }

    public @NotNull Channel newChannel(@NotNull GrpcConfig clientConfig) {
        ManagedChannelBuilder<?> channelBuilder = ManagedChannelBuilder.forTarget(
                "dns:///" + clientConfig.address()
        );

        if (clientConfig.usePlainText()) {
            channelBuilder.usePlaintext();
        }

        if (clientConfig.enableRetry()) {
            channelBuilder.enableRetry();
        }

        String serviceConfig = createServiceConfig(clientConfig);
        @SuppressWarnings("rawtypes")
        Map serviceConfigMap = this.serializationService.fromString(serviceConfig, Map.class);

        //noinspection unchecked
        channelBuilder.defaultServiceConfig(serviceConfigMap);

        ManagedChannel originalChannel = channelBuilder.build();

        GrpcClientInterceptor interceptor = new GrpcClientInterceptor(clientConfig.apiKey());
        return ClientInterceptors.intercept(originalChannel, interceptor);
    }

    private @NotNull String createServiceConfig(
            @NotNull GrpcConfig config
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
                config.loadBalancingPolicy(),
                config.retryMaxAttempts(),
                config.retryInitialBackoff(),
                config.retryMaxBackoff(),
                config.retryBackoffMultiplier(),
                this.serializationService.toString(
                        config.retryableStatusCodes(),
                        String[].class
                )
        );
    }
}
