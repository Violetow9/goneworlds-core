package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.ReceiveChat;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupMemberReceiveChatRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final GroupChatService groupChatService;

    @Inject
    public GroupMemberReceiveChatRabbitConsumer(
            TaskService taskService,
            GroupChatService groupChatService
    ) {
        this.taskService = taskService;
        this.groupChatService = groupChatService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        ReceiveChat receiveChat;
        try {
            receiveChat = ReceiveChat.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID senderId = UUID.fromString(receiveChat.getSenderId());
        UUID receiverId = UUID.fromString(receiveChat.getReceiverId());
        String chatMessage = receiveChat.getMessage();

        this.taskService.newSyncTask(() ->
                this.groupChatService.groupMemberChat(receiverId, senderId, chatMessage)
        ).execute();
    }
}
