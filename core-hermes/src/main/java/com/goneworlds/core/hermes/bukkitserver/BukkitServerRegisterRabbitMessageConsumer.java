package com.goneworlds.core.hermes.bukkitserver;

import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.astraeus.server.proxy.bukkit.RegisterMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 27/04/2024
 */

public class BukkitServerRegisterRabbitMessageConsumer implements RabbitMessageConsumer {
    private final BukkitServerService bukkitServerService;
    private final BukkitServerMapper bukkitServerMapper;

    @Inject
    public BukkitServerRegisterRabbitMessageConsumer(BukkitServerService bukkitServerService,
                                                     BukkitServerMapper bukkitServerMapper) {
        this.bukkitServerService = bukkitServerService;
        this.bukkitServerMapper = bukkitServerMapper;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        RegisterMessage registerMessage;
        try {
            registerMessage = RegisterMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        BukkitServer bukkitServer = this.bukkitServerMapper.fromProtoRegisterServerPayload(registerMessage);
        this.bukkitServerService.registerServer(bukkitServer);
    }
}
