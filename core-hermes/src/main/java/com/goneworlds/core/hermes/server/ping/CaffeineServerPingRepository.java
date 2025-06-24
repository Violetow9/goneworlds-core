package com.goneworlds.core.hermes.server.ping;

import com.github.benmanes.caffeine.cache.Cache;
import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.api.proxy.server.ServerPing;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Created by Violetow9 on 12/01/2025
 */

@RequiredArgsConstructor
public class CaffeineServerPingRepository implements ServerPingRepository {
    private final Cache<ProtocolVersion, ServerPing> cache;

    @Override
    public @NotNull Optional<ServerPing> getByProtocol(@NotNull ProtocolVersion protocolVersion) {
        return Optional.ofNullable(this.cache.getIfPresent(protocolVersion));
    }

    @Override
    public void save(@NotNull ProtocolVersion protocolVersion, @NotNull ServerPing serverPing) {
        this.cache.put(protocolVersion, serverPing);
    }
}
