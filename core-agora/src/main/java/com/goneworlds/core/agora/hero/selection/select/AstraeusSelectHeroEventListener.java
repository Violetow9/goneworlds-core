package com.goneworlds.core.agora.hero.selection.select;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.SelectHeroMessage;
import com.google.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 1/20/25
 */

public class AstraeusSelectHeroEventListener implements Listener {
    private final AstraeusRabbitPublisher rabbitPublisher;
    private final SelectHeroPriorityMapper selectHeroPriorityMapper;

    @Inject
    public AstraeusSelectHeroEventListener(
            AstraeusRabbitPublisher rabbitPublisher,
            SelectHeroPriorityMapper selectHeroPriorityMapper
    ) {
        this.rabbitPublisher = rabbitPublisher;
        this.selectHeroPriorityMapper = selectHeroPriorityMapper;
    }

    @EventHandler
    public void onSelectHero(SelectHeroEvent event) {
        SelectHeroMessage.Priority protoPriority = this.selectHeroPriorityMapper
                .toProto(event.getPriority())
                .orElseThrow();

        SelectHeroMessage selectHeroMessage = SelectHeroMessage.newBuilder()
                .setPlayerId(event.getPlayer().getUniqueId().toString())
                .setHeroId(event.getHero().id())
                .setPriority(protoPriority)
                .build();

        this.rabbitPublisher.publishMessage(
                "",
                "select_hero_selection",
                selectHeroMessage.toByteArray()
        );
    }
}
