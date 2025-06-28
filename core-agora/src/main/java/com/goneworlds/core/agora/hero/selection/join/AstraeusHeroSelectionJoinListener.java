package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.google.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class AstraeusHeroSelectionJoinListener implements Listener {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusHeroSelectionJoinListener(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @EventHandler
    public void onJoin(HeroSelectionJoinEvent event) {
        
    }
}
