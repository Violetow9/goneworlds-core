package com.goneworlds.core.hermes.player.connect;

import com.velocitypowered.api.event.ResultedEvent;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 02/12/2024
 */

public class AllowedPlayerConnectService implements PlayerConnectService {

    @Override
    public @NotNull ResultedEvent.ComponentResult connect(
            @NotNull UUID playerId,
            @NotNull String playerName,
            @NotNull String address
    ) {
        return ResultedEvent.ComponentResult.allowed();
    }
}
