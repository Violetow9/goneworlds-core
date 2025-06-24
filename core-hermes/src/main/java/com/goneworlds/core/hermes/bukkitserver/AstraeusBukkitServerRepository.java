package com.goneworlds.core.hermes.bukkitserver;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.server.proxy.bukkit.*;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 12/06/2024
 */

public class AstraeusBukkitServerRepository implements BukkitServerRepository {
    private final GrpcService grpcService;
    private final ProxyBukkitServiceGrpc.ProxyBukkitServiceBlockingStub proxyServiceBlockingStub;
    private final BukkitServerMapper bukkitServerMapper;

    @Inject
    public AstraeusBukkitServerRepository(GrpcService grpcService,
                                          ProxyBukkitServiceGrpc.ProxyBukkitServiceBlockingStub proxyServiceBlockingStub,
                                          BukkitServerMapper bukkitServerMapper) {
        this.grpcService = grpcService;
        this.proxyServiceBlockingStub = proxyServiceBlockingStub;
        this.bukkitServerMapper = bukkitServerMapper;
    }

    @Override
    public @NotNull CompletableFuture<BukkitServer> findById(@NotNull String serverId) {
        return this.grpcService.run(() -> {
            GetRequest request = GetRequest.newBuilder()
                    .setId(serverId)
                    .build();
            GetResponse response = this.proxyServiceBlockingStub.get(request);
            return this.bukkitServerMapper.fromProtoBukkitServer(response.getServer());
        });
    }

    @Override
    public @NotNull CompletableFuture<Set<BukkitServer>> findAll() {
        return this.grpcService.run(() -> {
            ListRequest request = ListRequest.newBuilder().build();
            ListResponse response = this.proxyServiceBlockingStub.list(request);

            Set<BukkitServer> bukkitServers = new HashSet<>();

            for (Server protoBukkitServer : response.getServersList()) {
                BukkitServer bukkitServer = this.bukkitServerMapper.fromProtoBukkitServer(protoBukkitServer);
                bukkitServers.add(bukkitServer);
            }

            return bukkitServers;
        });
    }
}
