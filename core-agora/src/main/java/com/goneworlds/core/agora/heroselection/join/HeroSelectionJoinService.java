package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelectionInternalErrorMessage;
import com.goneworlds.core.agora.heroselection.HeroSelectionMenuAdapter;
import com.goneworlds.core.agora.heroselection.HeroSelectionMessageSender;
import com.goneworlds.core.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.player.PlayerPendingService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionServiceGrpc;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.JoinRequest;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionJoinService {
    private static final Logger LOGGER = LoggerFactory.getLogger(HeroSelectionJoinService.class);

    private final PluginManager pluginManager;
    private final TaskService taskService;
    private final GrpcService grpcService;
    private final PlayerPendingService playerPendingService;
    private final HeroSelectionMessageSender heroSelectionMessageSender;
    private final HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub;
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public HeroSelectionJoinService(
            PluginManager pluginManager,
            TaskService taskService,
            GrpcService grpcService,
            PlayerPendingService playerPendingService,
            HeroSelectionMessageSender heroSelectionMessageSender,
            HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub,
            HeroSelectionRepository heroSelectionRepository
    ) {
        this.pluginManager = pluginManager;
        this.taskService = taskService;
        this.grpcService = grpcService;
        this.playerPendingService = playerPendingService;
        this.heroSelectionMessageSender = heroSelectionMessageSender;
        this.blockingStub = blockingStub;
        this.heroSelectionRepository = heroSelectionRepository;
    }

    public void joinHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        UUID playerId = player.getUniqueId();
        this.playerPendingService.addPending(playerId);

        JoinRequest request = JoinRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();

        this.grpcService.run(() -> this.blockingStub.join(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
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

                    this.menuService.openMenu(player, new HeroSelectionMenuAdapter(
                            this.menuService,
                            this.queueJoinService,
                            this.heroSelectionRepository,
                            this.heroSelectionLeaveService,
                            this.heroSelectionFiller,
                            heroSelection
                    ));


                }).execute());
    }
}
