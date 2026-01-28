package com.goneworlds.core.hermes.player.initialserver;

import com.goneworlds.proto.astraeus.server.proxy.bukkit.Server;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 01/05/2024
 */

public class InitialServerMapper {

    public @NotNull InitialServer fromProtoBukkitServer(@NotNull Server bukkitServer) {
        return new InitialServer(bukkitServer.getId(), bukkitServer.getAddress(), bukkitServer.getPort());
    }
}
