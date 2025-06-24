package com.goneworlds.core.hermes.bukkitserver;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 27/04/2024
 */

public record BukkitServer(
        @NotNull String name,
        @NotNull String address,
        int port
) {
}
