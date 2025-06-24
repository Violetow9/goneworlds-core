package com.goneworlds.core.hermes.player.connect;

import com.velocitypowered.api.event.ResultedEvent;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 (Paquito) on 20/02/2024
 */

public interface PlayerConnectService {
    @NotNull
    ResultedEvent.ComponentResult connect(@NotNull UUID playerId, @NotNull String playerName, @NotNull String address);
}
