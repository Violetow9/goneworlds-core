package com.goneworlds.agora.heroselection.join;

import com.goneworlds.agora.heroselection.*;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.lock.InteractionLocker;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.heroselection.HeroSelectionJoinRequest;
import com.goneworlds.proto.heroselection.HeroSelectionServiceGrpc;
import com.google.common.base.Preconditions;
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
public class JoinService {
    private static final Logger LOGGER = LoggerFactory.getLogger(JoinService.class);

    private final PluginManager pluginManager;
    private final TaskService taskService;
    private final GrpcService grpcService;
    private final InteractionLocker interactionLocker;
    private final MenuService menuService;
    private final HotbarService hotbarService;
    private final HeroSelectionMapper heroSelectionMapper;
    private final HeroSelectionMessageSender heroSelectionMessageSender;
    private final HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub;

    @Inject
    public JoinService(
            PluginManager pluginManager,
            TaskService taskService,
            GrpcService grpcService,
            InteractionLocker interactionLocker,
            MenuService menuService,
            HotbarService hotbarService,
            HeroSelectionMapper heroSelectionMapper,
            HeroSelectionMessageSender heroSelectionMessageSender,
            HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub
    ) {
        this.pluginManager = pluginManager;
        this.taskService = taskService;
        this.grpcService = grpcService;
        this.interactionLocker = interactionLocker;
        this.menuService = menuService;
        this.hotbarService = hotbarService;
        this.heroSelectionMapper = heroSelectionMapper;
        this.heroSelectionMessageSender = heroSelectionMessageSender;
        this.blockingStub = blockingStub;
    }

    public void joinHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        if (!this.interactionLocker.tryLock(player)) {
            return;
        }

        this.hotbarService.removeHotbar(player);

        this.grpcService.run(() -> this.blockingStub.heroSelectionJoin(HeroSelectionJoinRequest.newBuilder()
                        .setPlayerId(player.getUniqueId().toString())
                        .build()))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    this.interactionLocker.unlock(player);
                    if (throwable != null) {
                        LOGGER.error(
                                "Error while trying to join hero selection for player {}: {}",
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
                            HeroSelection heroSelection = this.heroSelectionMapper.fromProto(response.getSuccess().getHeroSelection());
                            this.pluginManager.callEvent(new JoinEvent(player, heroSelection));
                        }
                        case ERROR -> {
                            this.menuService.closeMenu(player);
                            HeroSelectionMessage message = switch (response.getError().getErrorCase()) {
                                case NOT_GROUP_LEADER -> new HeroSelectionNotGroupLeaderMessage();
                                case ERROR_NOT_SET -> new HeroSelectionInternalErrorMessage();
                            };
                            this.heroSelectionMessageSender.sendMessage(player, message);
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error(
                                    "Received empty response while trying to join hero selection for player {}",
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
