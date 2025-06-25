package com.goneworlds.core.hermes.bukkitserver;

import com.goneworlds.proto.astraeus.server.proxy.bukkit.RegisterMessage;
import com.goneworlds.proto.astraeus.server.proxy.bukkit.Server;
import com.velocitypowered.api.proxy.server.ServerInfo;
import org.jetbrains.annotations.NotNull;

import java.net.InetSocketAddress;

/**
 * Created by Violetow9 (Paquito) on 27/04/2024
 */

public class BukkitServerMapper {

    public @NotNull BukkitServer fromProtoBukkitServer(@NotNull Server bukkitServer) {
        return new BukkitServer(
                bukkitServer.getId(),
                bukkitServer.getAddress(),
                bukkitServer.getPort()
        );
    }

    public @NotNull ServerInfo toServerInfo(@NotNull BukkitServer server) {
        return new ServerInfo(
                server.name(),
                InetSocketAddress.createUnresolved(server.address(), server.port())
        );
    }

    public @NotNull BukkitServer fromProtoRegisterServerPayload(@NotNull RegisterMessage registerMessage) {
        return fromProtoBukkitServer(registerMessage.getServer());
    }
}
