package com.goneworlds.core.hermes.player.join;

import com.velocitypowered.api.proxy.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/01/2025
 */

public interface PlayerServerJoinService {
    void playerJoinServer(@NotNull Player player, @NotNull String serverId);
}
