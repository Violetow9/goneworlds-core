package com.goneworlds.core.agora.heroselection.leave;

import com.goneworlds.core.agora.heroselection.HeroSelectionMessageSender;
import com.goneworlds.core.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.agora.player.LobbyPlayerBinding;
import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.goneworlds.core.bukkit.player.PlayerProfile;
import com.goneworlds.core.bukkit.player.PlayerProfileRepository;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionLeaveRequest;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionServiceGrpc;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class LeaveService {
    private static final Logger LOGGER = LoggerFactory.getLogger(LeaveService.class);

    private final TaskService taskService;
    private final GrpcService grpcService;
    private final PlayerProfileRepository playerProfileRepository;
    private final MenuService menuService;
    private final HotbarService hotbarService;
    private final Hotbar hotbar;
    private final HeroSelectionMessageSender heroSelectionMessageSender;
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub;

    @Inject
    public LeaveService(
            TaskService taskService,
            GrpcService grpcService,
            PlayerProfileRepository playerProfileRepository,
            MenuService menuService,
            HotbarService hotbarService,
            @LobbyPlayerBinding Hotbar hotbar,
            HeroSelectionMessageSender heroSelectionMessageSender,
            HeroSelectionRepository heroSelectionRepository,
            HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub
    ) {
        this.taskService = taskService;
        this.playerProfileRepository = playerProfileRepository;
        this.grpcService = grpcService;
        this.menuService = menuService;
        this.hotbarService = hotbarService;
        this.hotbar = hotbar;
        this.heroSelectionMessageSender = heroSelectionMessageSender;
        this.heroSelectionRepository = heroSelectionRepository;
        this.blockingStub = blockingStub;
    }

    public void leaveHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        PlayerProfile playerProfile = this.playerProfileRepository.getById(player.getUniqueId()).orElseThrow();

        this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());

        this.menuService.closeMenu(player);
        this.hotbarService.giveHotbar(player, this.hotbar);

        HeroSelectionLeaveRequest request = HeroSelectionLeaveRequest.newBuilder()
                .setPlayerId(playerProfile.id().toString())
                .build();

        this.grpcService.run(() -> this.blockingStub.heroSelectionLeave(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error("Error while leaving hero selection for player {}", playerProfile.id(), throwable);
                        return;
                    }

                    if (!response.hasSuccess()) {
                        LOGGER.error(
                                "Received response not set error while leaving hero selection for player {}",
                                playerProfile.id()
                        );
                    }
                }).execute());
    }

    public void memberLeaveHeroSelection(@NotNull Player player, @NotNull PlayerProfile member) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());
        Preconditions.checkNotNull(member);

        this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());
        this.menuService.closeMenu(player);
        this.hotbarService.giveHotbar(player, this.hotbar);

        this.heroSelectionMessageSender.sendMessage(
                player,
                new LeaveSuccessMessage(member.name().displayName())
        );
    }
}
