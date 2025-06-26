package com.goneworlds.core.bukkit.group.invite;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 1/14/25
 */

public interface GroupInviteStrategy {
    @NotNull CompletableFuture<GroupInviteResult> invite(
            @NotNull UUID senderId,
            @NotNull String targetName
    );
}
