package com.goneworlds.core.hermes.bukkitserver;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/06/2024
 */

public interface BukkitServerService {
    void registerServer(@NotNull BukkitServer server);

    void unregisterServer(@NotNull String serverId);
}
