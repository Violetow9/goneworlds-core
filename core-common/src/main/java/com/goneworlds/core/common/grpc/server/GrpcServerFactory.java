package com.goneworlds.core.common.grpc.server;

import com.google.inject.Inject;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.ServerServiceDefinition;
import io.grpc.protobuf.services.HealthStatusManager;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 (Paquito) on 11/26/23
 */

public class GrpcServerFactory {
    private final Set<ServerServiceDefinition> services;

    @Inject
    public GrpcServerFactory(Set<ServerServiceDefinition> services) {
        this.services = services;
    }

    public @NotNull Server createServer() {
        int port = Integer.parseInt(System.getenv("GRPC_SERVER_PORT"));
        ServerBuilder<?> builder = ServerBuilder.forPort(port);

        this.services.forEach(builder::addService);

        boolean useHealthCheckService = Boolean.parseBoolean(System.getenv("GRPC_SERVER_USE_HEALTH_CHECK_SERVICE"));
        int keepAliveTime = Integer.parseInt(System.getenv("GRPC_SERVER_KEEP_ALIVE_TIME"));
        TimeUnit keepAliveTimeUnit = TimeUnit.valueOf(System.getenv("GRPC_SERVER_KEEP_ALIVE_TIME_UNIT"));
        int keepAliveTimeout = Integer.parseInt(System.getenv("GRPC_SERVER_KEEP_ALIVE_TIMEOUT"));
        TimeUnit keepAliveTimeoutUnit = TimeUnit.valueOf(System.getenv("GRPC_SERVER_KEEP_ALIVE_TIMEOUT_UNIT"));
        boolean permitKeepAliveWithoutCalls = Boolean.parseBoolean(System.getenv("GRPC_SERVER_PERMIT_KEEP_ALIVE_WITHOUT_CALLS"));
        int maxConnectionIdle = Integer.parseInt(System.getenv("GRPC_SERVER_MAX_CONNECTION_IDLE"));
        TimeUnit maxConnectionIdleUnit = TimeUnit.valueOf(System.getenv("GRPC_SERVER_MAX_CONNECTION_IDLE_UNIT"));
        int maxConnectionAge = Integer.parseInt(System.getenv("GRPC_SERVER_MAX_CONNECTION_AGE"));
        TimeUnit maxConnectionAgeUnit = TimeUnit.valueOf(System.getenv("GRPC_SERVER_MAX_CONNECTION_AGE_UNIT"));
        int maxConnectionAgeGrace = Integer.parseInt(System.getenv("GRPC_SERVER_MAX_CONNECTION_AGE_GRACE"));
        TimeUnit maxConnectionAgeGraceUnit = TimeUnit.valueOf(System.getenv("GRPC_SERVER_MAX_CONNECTION_AGE_GRACE_UNIT"));

        if (useHealthCheckService) {
            builder.addService(new HealthStatusManager().getHealthService());
        }

        builder.keepAliveTime(keepAliveTime, keepAliveTimeUnit)
                .keepAliveTimeout(keepAliveTimeout, keepAliveTimeoutUnit)
                .permitKeepAliveWithoutCalls(permitKeepAliveWithoutCalls)
                .maxConnectionIdle(maxConnectionIdle, maxConnectionIdleUnit)
                .maxConnectionAge(maxConnectionAge, maxConnectionAgeUnit)
                .maxConnectionAgeGrace(maxConnectionAgeGrace, maxConnectionAgeGraceUnit);

        return builder.build();
    }
}
