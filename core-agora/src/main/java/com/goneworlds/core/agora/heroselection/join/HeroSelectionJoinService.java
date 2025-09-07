package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelection;
import com.goneworlds.core.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.player.PlayerPendingService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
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
    private final PlayerPendingService playerPendingService;
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionJoinStrategy heroSelectionJoinStrategy;

    @Inject
    public HeroSelectionJoinService(
            PluginManager pluginManager,
            TaskService taskService,
            PlayerPendingService playerPendingService,
            HeroSelectionRepository heroSelectionRepository,
            HeroSelectionJoinStrategy heroSelectionJoinStrategy
    ) {
        this.pluginManager = pluginManager;
        this.taskService = taskService;
        this.playerPendingService = playerPendingService;
        this.heroSelectionRepository = heroSelectionRepository;
        this.heroSelectionJoinStrategy = heroSelectionJoinStrategy;
    }

    public void playerJoinHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        UUID playerId = player.getUniqueId();
        this.playerPendingService.addPending(playerId);

        this.heroSelectionJoinStrategy.join(playerId)
                .orTimeout(10, TimeUnit.SECONDS)
                .exceptionally(throwable -> new InternalErrorHeroSelectionJoinHandler())
                .thenAccept(joinHandler ->
                        this.taskService.newSyncTask(() -> {
                            this.playerPendingService.removePending(playerId);

                            if (!player.isConnected()) {
                                return;
                            }

                            joinHandler.joinHeroSelection(player);
                        }).execute()
                )
                .whenComplete((heroSelection, throwable) ->
                        this.taskService.newSyncTask(() -> {


                            if (throwable instanceof HeroSelectionJoinNotLeaderException) {
                                this.pluginManager.callEvent(new HeroSelectionJoinFailEvent(
                                        player,
                                        HeroSelectionJoinFailReason.PLAYER_NOT_GROUP_LEADER
                                ));
                                return;
                            }

                            if (throwable != null) {
                                LOGGER.error("Failed to join hero selection for player {}: {}",
                                        player.getName(), throwable.getMessage(), throwable
                                );
                                this.pluginManager.callEvent(new HeroSelectionJoinFailEvent(
                                        player,
                                        HeroSelectionJoinFailReason.INTERNAL_ERROR
                                ));
                                return;
                            }

                            LOGGER.info("Player {} joined hero selection: {}", player.getName(), heroSelection);


                            this.pluginManager.callEvent(new HeroSelectionJoinEvent(
                                    player,
                                    heroSelection)
                            );

                        }).execute());
    }

    public void leaderJoinHeroSelection(
            @NotNull Player player,
            @NotNull HeroSelection heroSelection
    ) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(heroSelection);
        Preconditions.checkArgument(player.isConnected());

        this.pluginManager.callEvent(
                new HeroSelectionJoinEvent(
                        player,
                        heroSelection
                )
        );
    }
}
