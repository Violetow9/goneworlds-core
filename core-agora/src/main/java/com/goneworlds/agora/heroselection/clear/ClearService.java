package com.goneworlds.agora.heroselection.clear;

import com.goneworlds.agora.heroselection.HeroSelection;
import com.goneworlds.agora.heroselection.HeroSelectionMember;
import com.goneworlds.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.goneworlds.proto.heroselection.HeroSelectionClearedEvent;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 9/28/25
 */

@Singleton
public class ClearService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ClearService.class);

    private final PluginManager pluginManager;
    private final AstraeusRabbitPublisher rabbitPublisher;
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public ClearService(
            PluginManager pluginManager,
            AstraeusRabbitPublisher rabbitPublisher,
            HeroSelectionRepository heroSelectionRepository
    ) {
        this.pluginManager = pluginManager;
        this.rabbitPublisher = rabbitPublisher;
        this.heroSelectionRepository = heroSelectionRepository;
    }

    public void clear(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        HeroSelection heroSelection = this.heroSelectionRepository
                .getByPlayerId(player.getUniqueId())
                .orElseThrow(() -> {
                    LOGGER.error("Failed to fetch hero selection for player {}", player.getUniqueId());
                    return new IllegalStateException("Failed to fetch hero selection");
                });

        HeroSelectionMember member = heroSelection
                .getMemberById(player.getUniqueId())
                .orElseThrow(() -> {
                    LOGGER.error("Player {} is not a member of the hero selection", player.getUniqueId());
                    return new IllegalStateException("Player is not a member of the hero selection");
                });

        this.pluginManager.callEvent(new ClearEvent(player, member));

        this.rabbitPublisher.publishMessage(
                "",
                HeroSelectionClearedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey),
                HeroSelectionClearedEvent.newBuilder()
                        .setPlayerId(member.profile().id().toString())
                        .build()
                        .toByteArray()
        );
    }
}
