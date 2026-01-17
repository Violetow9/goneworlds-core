package com.goneworlds.agora.heroselection.select;

import com.goneworlds.agora.hero.Hero;
import com.goneworlds.agora.heroselection.HeroSelection;
import com.goneworlds.agora.heroselection.HeroSelectionMember;
import com.goneworlds.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.lock.InteractionLocker;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.heroselection.HeroSelectionSelectRequest;
import com.goneworlds.proto.heroselection.HeroSelectionServiceGrpc;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 08/01/2025
 */

@Singleton
public class SelectService {
    private static final Logger LOGGER = LoggerFactory.getLogger(SelectService.class);

    private final PluginManager pluginManager;
    private final TaskService taskService;
    private final GrpcService grpcService;
    private final InteractionLocker interactionLocker;
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub;

    @Inject
    public SelectService(
            PluginManager pluginManager,
            TaskService taskService,
            GrpcService grpcService,
            InteractionLocker interactionLocker,
            HeroSelectionRepository heroSelectionRepository,
            HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub
    ) {
        this.pluginManager = pluginManager;
        this.taskService = taskService;
        this.grpcService = grpcService;
        this.interactionLocker = interactionLocker;
        this.blockingStub = blockingStub;
        this.heroSelectionRepository = heroSelectionRepository;
    }

    public void select(
            @NotNull Player player,
            @NotNull Hero hero
    ) {
        HeroSelection heroSelection = this.heroSelectionRepository.getByPlayerId(player.getUniqueId()).orElseThrow();
        HeroSelectionMember member = heroSelection.getMemberById(player.getUniqueId()).orElseThrow();

        if (member.isHeroSelected(hero)) {
            return;
        }

        if (member.isSelectionFull(3)) {
            return;
        }

        SelectPriority priority = switch (member.selectedHeroes().size()) {
            case 0 -> SelectPriority.PRIMARY;
            case 1 -> SelectPriority.SECONDARY;
            case 2 -> SelectPriority.TERTIARY;
            default -> throw new IllegalStateException("Member has already selected maximum number of heroes");
        };

        if (!this.interactionLocker.tryLock(player)) {
            return;
        }

        this.grpcService.run(() -> this.blockingStub.heroSelectionSelect(HeroSelectionSelectRequest.newBuilder()
                        .setPlayerId(player.getUniqueId().toString())
                        .setHeroSlug(hero.slug())
                        .build()))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    this.interactionLocker.unlock(player);
                    if (throwable != null) {
                        LOGGER.error(
                                "Failed to select hero {} for player {}",
                                hero.slug(), player.getUniqueId(), throwable
                        );
                        return;
                    }
                    switch (response.getResponseCase()) {
                        case SUCCESS -> this.pluginManager.callEvent(new SelectEvent(
                                player,
                                member,
                                hero,
                                priority
                        ));
                        case ERROR -> LOGGER.error(
                                "Error selecting hero {} for player {}: {}",
                                hero.slug(),
                                player.getUniqueId(),
                                response.getError()
                        );
                        case RESPONSE_NOT_SET -> LOGGER.error(
                                "Received unset response when player {} tried to select hero {}",
                                player.getUniqueId(),
                                hero.slug()
                        );
                    }
                }).execute());
    }
}
