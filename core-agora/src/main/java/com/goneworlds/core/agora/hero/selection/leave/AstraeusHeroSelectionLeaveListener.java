package com.goneworlds.core.agora.hero.selection.leave;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.LeaveMessage;
import com.google.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class AstraeusHeroSelectionLeaveListener implements Listener {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusHeroSelectionLeaveListener(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @EventHandler
    public void onLeave(HeroSelectionLeaveEvent event) {
        LeaveMessage leaveMessage = LeaveMessage.newBuilder()
                .setPlayerId(event.getPlayer().getUniqueId().toString())
                .build();
        this.rabbitPublisher.publishMessage(
                "",
                "leave_hero_selection",
                leaveMessage.toByteArray()
        );
    }
}
