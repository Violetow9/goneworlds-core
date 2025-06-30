package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.core.agora.hero.HeroRepository;
import com.goneworlds.core.agora.hero.selection.HeroSelection;
import com.goneworlds.core.agora.hero.selection.HeroSelectionMenuAdapter;
import com.goneworlds.core.agora.hero.selection.HeroSelectionRepository;
import com.goneworlds.core.agora.hero.selection.leave.HeroSelectionLeaveService;
import com.goneworlds.core.agora.hero.selection.select.SelectHeroService;
import com.goneworlds.core.agora.queue.join.QueueJoinService;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.JoinRequest;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionJoinService {
    private final Plugin plugin;
    private final TaskService taskService;
    private final MenuService menuService;
    private final QueueJoinService queueJoinService;
    private final HeroRepository heroRepository;
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionLeaveService heroSelectionLeaveService;
    private final SelectHeroService selectHeroService;
    private final HeroSelectionJoinStrategy heroSelectionJoinStrategy;

    @Inject
    public HeroSelectionJoinService(
            Plugin plugin,
            TaskService taskService,
            MenuService menuService,
            QueueJoinService queueJoinService,
            HeroRepository heroRepository,
            HeroSelectionRepository heroSelectionRepository,
            HeroSelectionLeaveService heroSelectionLeaveService,
            SelectHeroService selectHeroService,
            HeroSelectionJoinStrategy heroSelectionJoinStrategy
    ) {
        this.plugin = plugin;
        this.taskService = taskService;
        this.menuService = menuService;
        this.queueJoinService = queueJoinService;
        this.heroRepository = heroRepository;
        this.heroSelectionRepository = heroSelectionRepository;
        this.heroSelectionLeaveService = heroSelectionLeaveService;
        this.selectHeroService = selectHeroService;
        this.heroSelectionJoinStrategy = heroSelectionJoinStrategy;
    }

    public void playerJoinHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        UUID playerId = player.getUniqueId();
        JoinRequest joinRequest = JoinRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();

        this.heroSelectionJoinStrategy.join(playerId)
                .orTimeout(10, TimeUnit.SECONDS)
                .exceptionally(throwable -> {
                    return HeroSelectionJoinResult.INTERNAL_ERROR;
                })
                .thenAccept(result -> {
                    this.taskService.newSyncTask(() -> {
                        if (!player.isConnected()) {
                        }

                    }).execute();
                });

        this.grpcService.run(() -> this.heroSelectionServiceBlockingStub.join(joinRequest))
                .exceptionally(throwable -> {
                    player.sendMessage("An error occurred while joining the hero selection. Please try again later.");
                    return null;
                })
                .whenComplete((joinResponse, throwable) -> {
                    this.heroSelectionRepository.save(heroSelection);
                    this.plugin.getServer().getPluginManager().callEvent(new HeroSelectionJoinEvent(player));
                    this.menuService.openMenu(player, new HeroSelectionMenuAdapter(
                            this.menuService,
                            this.queueJoinService,
                            this.heroRepository,
                            this.heroSelectionRepository,
                            this.heroSelectionLeaveService,
                            this.selectHeroService,
                            heroSelection
                    ));
                });
    }

    public void leaderJoinHeroSelection(@NotNull Player player, @NotNull HeroSelection heroSelection) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(heroSelection);
        Preconditions.checkArgument(player.isConnected());

        this.heroSelectionRepository.save(heroSelection);
        this.menuService.openMenu(player, new HeroSelectionMenuAdapter(
                this.menuService,
                this.queueJoinService,
                this.heroRepository,
                this.heroSelectionRepository,
                this.heroSelectionLeaveService,
                this.selectHeroService,
                heroSelection
        ));
    }
}
