package com.goneworlds.core.bukkit.group.info;

import com.goneworlds.proto.astraeus.group.GetFromPlayerResponse;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 17/09/2025
 */

public interface GroupInfoStrategy {
    @NotNull CompletableFuture<GetFromPlayerResponse> getGroup(@NotNull UUID playerId);
}
