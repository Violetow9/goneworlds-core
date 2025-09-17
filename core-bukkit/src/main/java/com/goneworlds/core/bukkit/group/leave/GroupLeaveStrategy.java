package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.proto.astraeus.player.group.GroupLeaveResponse;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 13/09/2025
 */

public interface GroupLeaveStrategy {
    @NotNull CompletableFuture<GroupLeaveResponse> leave(@NotNull UUID playerId);
}
