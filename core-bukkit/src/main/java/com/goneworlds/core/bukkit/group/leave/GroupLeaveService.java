package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.group.GroupRepository;
import com.goneworlds.core.bukkit.group.InternalErrorGroupMessage;
import com.goneworlds.core.bukkit.group.NotInGroupMessage;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupLeaveService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupLeaveService.class);

    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final GroupRepository groupRepository;
    private final GroupMessageSender groupMessageSender;
    private final GroupLeaveStrategy groupLeaveStrategy;

    @Inject
    public GroupLeaveService(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            GroupRepository groupRepository,
            GroupMessageSender groupMessageSender,
            GroupLeaveStrategy groupLeaveStrategy
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.groupRepository = groupRepository;
        this.groupMessageSender = groupMessageSender;
        this.groupLeaveStrategy = groupLeaveStrategy;
    }

    public void leave(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        this.groupLeaveStrategy.leave(player.getUniqueId())
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to leave a group",
                                player.getUniqueId(),
                                throwable
                        );
                        return;
                    }

                    if (response.hasSuccess()) {
                        this.groupRepository.delete(player.getUniqueId());
                        this.groupMessageSender.sendGroupMessage(
                                player,
                                new SuccessGroupLeaveMessage()
                        );
                        return;
                    }

                    if (response.hasError() && response.getError().hasNotInGroup()) {
                        this.groupMessageSender.sendGroupMessage(
                                player,
                                new NotInGroupMessage()
                        );
                        return;
                    }

                    this.groupMessageSender.sendGroupMessage(
                            player,
                            new InternalErrorGroupMessage()
                    );

                    LOGGER.error(
                            "An unknown error occurred while player {} was trying to leave a group. Response: {}",
                            player.getUniqueId(),
                            response
                    );

                }).execute());
    }

    public void groupMemberLeave(@NotNull UUID playerId, @NotNull String leaverName) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(leaverName);

        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();

        this.groupMessageSender.sendGroupMessage(
                player,
                new MemberLeaveGroupMessage(leaverName)
        );
    }
}
