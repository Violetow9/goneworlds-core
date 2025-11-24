package com.goneworlds.agora.heroselection.leave;

import com.goneworlds.core.bukkit.player.PlayerProfile;
import com.goneworlds.core.bukkit.player.PlayerProfileRepository;
import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.goneworlds.proto.heroselection.HeroSelectionLeftEvent;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class LeaveService {
    private final PluginManager pluginManager;
    private final AstraeusRabbitPublisher rabbitPublisher;
    private final PlayerProfileRepository playerProfileRepository;

    @Inject
    public LeaveService(
            PluginManager pluginManager,
            AstraeusRabbitPublisher rabbitPublisher,
            PlayerProfileRepository playerProfileRepository
    ) {
        this.pluginManager = pluginManager;
        this.rabbitPublisher = rabbitPublisher;
        this.playerProfileRepository = playerProfileRepository;
    }

    public void leaveHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        PlayerProfile profile = this.playerProfileRepository.getById(player.getUniqueId()).orElseThrow();

        this.pluginManager.callEvent(new LeaveEvent(player, profile));

        this.rabbitPublisher.publishMessage(
                "",
                HeroSelectionLeftEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey),
                HeroSelectionLeftEvent.newBuilder()
                        .setPlayerId(player.getUniqueId().toString())
                        .build()
                        .toByteArray()
        );
    }
}
