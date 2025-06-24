package com.goneworlds.core.hermes.player.initialserver;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 01/05/2024
 */

public record InitialServer(
        @NotNull String id,
        @NotNull String address,
        int port
) {
}
