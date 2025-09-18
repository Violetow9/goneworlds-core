package com.goneworlds.core.bukkit.group.invitation.accept;

import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class MemberGroupInvitationAcceptRabbitConsumer implements RabbitMessageConsumer {
    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {

    }
}
