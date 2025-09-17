package com.goneworlds.core.bukkit.group.info;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.group.InternalErrorGroupMessage;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupInfoCommandExecutor implements GroupCommandExecutor {
    private final TaskService taskService;
    private final GroupMessageSender groupMessageSender;
    private final GroupInfoService groupInfoService;

    @Inject
    public GroupInfoCommandExecutor(
            TaskService taskService,
            GroupMessageSender groupMessageSender,
            GroupInfoService groupInfoService
    ) {
        this.taskService = taskService;
        this.groupMessageSender = groupMessageSender;
        this.groupInfoService = groupInfoService;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        this.groupInfoService.getGroup(sender.getUniqueId())
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((group, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        this.groupMessageSender.sendGroupMessage(sender, new InternalErrorGroupMessage());
                        return;
                    }

                    this.groupMessageSender.sendGroupMessage(sender, new GroupInfoMessage(group));
                }).execute());
        return true;
    }
}
