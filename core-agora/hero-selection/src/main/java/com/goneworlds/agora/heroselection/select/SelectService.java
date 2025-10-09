package com.goneworlds.agora.heroselection.select;

import com.goneworlds.agora.hero.Hero;
import com.goneworlds.agora.heroselection.HeroSelectionInternalErrorMessage;
import com.goneworlds.agora.heroselection.HeroSelectionMessage;
import com.goneworlds.agora.heroselection.HeroSelectionMessageSender;
import com.goneworlds.agora.heroselection.HeroSelectionNotInMessage;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionSelectHeroRequest;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionServiceGrpc;
import com.google.inject.Inject;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class SelectService {
    private static final Logger LOGGER = LoggerFactory.getLogger(SelectService.class);

    private final TaskService taskService;
    private final GrpcService grpcService;
    private final HeroSelectionMessageSender heroSelectionMessageSender;
    private final HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub;
    private final SelectPriorityMapper selectPriorityMapper;
    private final SelectMenu selectMenu;

    @Inject
    public SelectService(
            TaskService taskService,
            GrpcService grpcService,
            HeroSelectionMessageSender heroSelectionMessageSender,
            HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub,
            SelectPriorityMapper selectPriorityMapper,
            SelectMenu selectMenu
    ) {
        this.taskService = taskService;
        this.grpcService = grpcService;
        this.heroSelectionMessageSender = heroSelectionMessageSender;
        this.blockingStub = blockingStub;
        this.selectPriorityMapper = selectPriorityMapper;
        this.selectMenu = selectMenu;
    }

    public void select(
            @NotNull Player player,
            @NotNull Hero hero
    ) {
        HeroSelectionSelectHeroRequest request = HeroSelectionSelectHeroRequest.newBuilder()
                .setPlayerId(player.getUniqueId().toString())
                .setHeroId(hero.id())
                .build();

        this.grpcService.run(() -> this.blockingStub.heroSelectionSelectHero(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "Error while trying to select hero {} for player {}: {}",
                                hero.id(),
                                player.getName(),
                                throwable.getMessage()
                        );
                        this.heroSelectionMessageSender.sendMessage(
                                player,
                                new HeroSelectionInternalErrorMessage()
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> {
                            SelectPriority priority = this.selectPriorityMapper
                                    .fromProto(response.getSuccess().getPriority())
                                    .orElseThrow();
                            this.selectMenu.selectHero(
                                    hero
                            );
                            player.playSound(
                                    player,
                                    Sound.ENTITY_PLAYER_LEVELUP,
                                    1.0f,
                                    1.0f
                            );
                        }
                        case ERROR -> {
                            HeroSelectionMessage message = switch (response.getError().getErrorCase()) {
                                case NOT_IN_HERO_SELECTION -> new HeroSelectionNotInMessage();
                                case ERROR_NOT_SET -> new HeroSelectionInternalErrorMessage();
                            };
                            this.heroSelectionMessageSender.sendMessage(
                                    player,
                                    message
                            );
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error(
                                    "Unknown error while trying to select hero for player {}",
                                    player.getName()
                            );
                            this.heroSelectionMessageSender.sendMessage(
                                    player,
                                    new HeroSelectionInternalErrorMessage()
                            );
                        }
                    }
                }).execute());
    }
}
