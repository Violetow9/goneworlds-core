package com.goneworlds.core.hermes.bukkitserver;

import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.astraeus.server.proxy.bukkit.UnregisterMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 27/04/2024
 */

public class BukkitServerUnregisterRabbitMessageConsumer implements RabbitMessageConsumer {
    private final BukkitServerService bukkitServerService;

    @Inject
    public BukkitServerUnregisterRabbitMessageConsumer(BukkitServerService bukkitServerService) {
        this.bukkitServerService = bukkitServerService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        UnregisterMessage unregisterMessage;
        try {
            unregisterMessage = UnregisterMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        this.bukkitServerService.unregisterServer(unregisterMessage.getId());
    }
}
