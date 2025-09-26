package com.goneworlds.agora.heroselection.select;

import com.goneworlds.agora.hero.Hero;
import com.goneworlds.agora.heroselection.HeroSelectionQueueEntry;
import com.goneworlds.agora.heroselection.HeroSelectionQueueEntryMember;
import com.goneworlds.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.api.menu.MenuButton;
import com.goneworlds.core.bukkit.api.menu.MenuButtons;
import com.goneworlds.core.bukkit.api.menu.MenuService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionServiceGrpc;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class SelectService {
    private final TaskService taskService;
    private final GrpcService grpcService;
    private final MenuService menuService;
    private final HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub;
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public SelectService(
            TaskService taskService,
            GrpcService grpcService,
            MenuService menuService,
            HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub,
            HeroSelectionRepository heroSelectionRepository
    ) {
        this.taskService = taskService;
        this.grpcService = grpcService;
        this.menuService = menuService;
        this.blockingStub = blockingStub;
        this.heroSelectionRepository = heroSelectionRepository;
    }

    public void select(
            @NotNull MenuButtons buttons,
            @NotNull HeroSelectionQueueEntry queueEntry,
            @NotNull HeroSelectionQueueEntryMember member,
            @NotNull Hero hero,
            @NotNull SelectPriority priority
    ) {
        member.selectHero(priority, hero);
        buttons.set(
                priority.getRow(),
                member.column(),
                MenuButton.of(hero::icon)
        );
    }
}
