package com.goneworlds.core.hermes.player.join;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import com.velocitypowered.api.proxy.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class DefaultPlayerServerJoinService implements PlayerServerJoinService {
    private final PlayerServerJoinStrategy playerServerJoinStrategy;

    @Inject
    public DefaultPlayerServerJoinService(PlayerServerJoinStrategy playerServerJoinStrategy) {
        this.playerServerJoinStrategy = playerServerJoinStrategy;
    }

    @Override
    public void playerJoinServer(@NotNull Player player, @NotNull String serverId) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(serverId);

        this.playerServerJoinStrategy.onPlayerServerJoin(player.getUniqueId(), serverId);
    }
}
