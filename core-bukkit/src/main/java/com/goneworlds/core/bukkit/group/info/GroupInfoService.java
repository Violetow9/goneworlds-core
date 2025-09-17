package com.goneworlds.core.bukkit.group.info;

import com.goneworlds.core.bukkit.group.Group;
import com.goneworlds.core.bukkit.group.GroupMapper;
import com.goneworlds.proto.astraeus.group.GetFromPlayerResponse;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class GroupInfoService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupInfoService.class);

    private final GroupMapper groupMapper;
    private final GroupInfoStrategy groupInfoStrategy;

    @Inject
    public GroupInfoService(
            GroupMapper groupMapper,
            GroupInfoStrategy groupInfoStrategy
    ) {
        this.groupMapper = groupMapper;
        this.groupInfoStrategy = groupInfoStrategy;
    }

    public @NotNull CompletableFuture<Group> getGroup(@NotNull UUID playerId) {
        Preconditions.checkNotNull(playerId);

        return this.groupInfoStrategy.getGroup(playerId)
                .orTimeout(10, TimeUnit.SECONDS)
                .exceptionally(throwable -> {
                    LOGGER.error(
                            "An error occurred while fetching group info for player {}",
                            playerId,
                            throwable
                    );
                    return null;
                })
                .thenApplyAsync(response -> switch (response.getResponseCase()) {
                    case SUCCESS -> {
                        GetFromPlayerResponse.Success success = response.getSuccess();
                        yield this.groupMapper.fromProto(success.getGroup());
                    }
                    case ERROR ->
                            throw new IllegalStateException("Failed to get group info: " + response.getError().getErrorCase());
                    case RESPONSE_NOT_SET -> throw new IllegalStateException("Response not set");
                });
    }
}
