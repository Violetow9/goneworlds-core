package com.goneworlds.core.agora.heroselection.leave;

import com.goneworlds.core.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.LeaveMessage;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionLeaveService {
    private final AstraeusRabbitPublisher rabbitPublisher;
    private final MenuService menuService;
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public HeroSelectionLeaveService(
            AstraeusRabbitPublisher rabbitPublisher,
            MenuService menuService,
            HeroSelectionRepository heroSelectionRepository
    ) {
        this.rabbitPublisher = rabbitPublisher;
        this.menuService = menuService;
        this.heroSelectionRepository = heroSelectionRepository;
    }

    public void leaveHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        this.menuService.closeMenu(player);
        this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());

        LeaveMessage leaveMessage = LeaveMessage.newBuilder()
                .setPlayerId(player.getUniqueId().toString())
                .build();

        this.rabbitPublisher.publishMessage(
                "",
                "leave_hero_selection",
                leaveMessage.toByteArray()
        );
    }
}
