package com.goneworlds.core.hermes.server.ping;

import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.api.proxy.server.ServerPing;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Created by Violetow9 on 12/01/2025
 */

public interface ServerPingRepository {
    @NotNull Optional<ServerPing> getByProtocol(@NotNull ProtocolVersion protocolVersion);

    void save(@NotNull ProtocolVersion protocolVersion, @NotNull ServerPing serverPing);
}
