package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelection;
import com.goneworlds.core.agora.heroselection.HeroSelectionFiller;
import com.goneworlds.core.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.agora.heroselection.leave.HeroSelectionLeaveService;
import com.goneworlds.core.agora.queue.join.QueueJoinService;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionServiceGrpc;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.JoinRequest;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.JoinResponse;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class AstraeusHeroSelectionJoinStrategy implements HeroSelectionJoinStrategy {
    private final GrpcService grpcService;
    private final HeroSelectionJoinMapper heroSelectionJoinMapper;
    private final HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub stub;
    private final InternalErrorHeroSelectionJoinHandler internalErrorHeroSelectionJoinHandler;
    private final NotGroupLeaderHeroSelectionJoinHandler notGroupLeaderHeroSelectionJoinHandler;
    private final HotbarService hotbarService;
    private final MenuService menuService;
    private final QueueJoinService queueJoinService;
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionLeaveService heroSelectionLeaveService;
    private final HeroSelectionFiller heroSelectionFiller;

    @Inject
    public AstraeusHeroSelectionJoinStrategy(
            GrpcService grpcService,
            HeroSelectionJoinMapper heroSelectionJoinMapper,
            HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub stub,
            InternalErrorHeroSelectionJoinHandler internalErrorHeroSelectionJoinHandler,
            NotGroupLeaderHeroSelectionJoinHandler notGroupLeaderHeroSelectionJoinHandler,
            HotbarService hotbarService,
            MenuService menuService,
            QueueJoinService queueJoinService,
            HeroSelectionRepository heroSelectionRepository,
            HeroSelectionLeaveService heroSelectionLeaveService,
            HeroSelectionFiller heroSelectionFiller
    ) {
        this.grpcService = grpcService;
        this.heroSelectionJoinMapper = heroSelectionJoinMapper;
        this.stub = stub;
        this.internalErrorHeroSelectionJoinHandler = internalErrorHeroSelectionJoinHandler;
        this.notGroupLeaderHeroSelectionJoinHandler = notGroupLeaderHeroSelectionJoinHandler;
        this.hotbarService = hotbarService;
        this.menuService = menuService;
        this.queueJoinService = queueJoinService;
        this.heroSelectionRepository = heroSelectionRepository;
        this.heroSelectionLeaveService = heroSelectionLeaveService;
        this.heroSelectionFiller = heroSelectionFiller;
    }

    @Override
    public @NotNull CompletableFuture<HeroSelectionJoinHandler> join(@NotNull UUID playerId) {
        JoinRequest request = JoinRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();

        return this.grpcService.run(() -> this.stub.join(request))
                .thenApply(joinResponse -> {
                    JoinResponse.ResponseCase responseCase = joinResponse.getResponseCase();
                    return switch (responseCase) {
                        case RESPONSE_NOT_SET -> this.internalErrorHeroSelectionJoinHandler;
                        case NOT_GROUP_LEADER -> this.notGroupLeaderHeroSelectionJoinHandler;
                        case JOINED -> {
                            HeroSelection heroSelection = this.heroSelectionJoinMapper.fromProto(
                                    playerId,
                                    joinResponse.getJoined()
                            );
                            this.heroSelectionRepository.save(heroSelection);
                            yield new SuccessHeroSelectionJoinHandler(
                                    this.menuService,
                                    this.queueJoinService,
                                    this.heroSelectionRepository,
                                    this.heroSelectionLeaveService,
                                    this.heroSelectionFiller,
                                    heroSelection
                            );
                        }
                        default -> throw new IllegalStateException("Unexpected response case: " + responseCase);
                    };
                });
    }
}
