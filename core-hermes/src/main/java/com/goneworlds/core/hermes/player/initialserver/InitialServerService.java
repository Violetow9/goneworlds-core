package com.goneworlds.core.hermes.player.initialserver;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 (Paquito) on 29/02/2024
 */

public interface InitialServerService {
    @NotNull
    InitialServer findInitialServer(@NotNull UUID playerId) throws IllegalArgumentException;
}
