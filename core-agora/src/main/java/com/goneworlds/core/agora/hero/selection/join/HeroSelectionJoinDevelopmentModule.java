package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.core.agora.hero.selection.HeroSelection;
import com.goneworlds.core.agora.hero.selection.HeroSelectionQueueEntry;
import com.goneworlds.core.agora.hero.selection.HeroSelectionQueueEntryMember;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionJoinDevelopmentModule extends AbstractModule {

    @Provides
    @Singleton
    public HeroSelectionJoinStrategy provideHeroSelectionJoinStrategy() {
        return new HeroSelectionJoinStrategy() {
            @Override
            public @NotNull CompletableFuture<HeroSelectionJoinResult> join(@NotNull UUID playerId) {
                return CompletableFuture.completedFuture(HeroSelectionJoinResult.ALLOWED);
            }
        };
    }

    @ProvidesIntoSet
    @Singleton
    public Listener providePlayerJoinEventListener(TaskService taskService, HeroSelectionJoinService heroSelectionJoinService) {
        return new Listener() {
            @EventHandler
            public void onJoin(PlayerJoinEvent event) {
                taskService.newSyncDelayedTask(() -> {
                    Map<UUID, HeroSelectionQueueEntryMember> memberMap = new HashMap<>();
                    memberMap.put(event.getPlayer().getUniqueId(), new HeroSelectionQueueEntryMember(
                            event.getPlayer().getUniqueId(),
                            event.getPlayer().getName(),
                            1
                    ));
                    HeroSelectionQueueEntry queueEntry = new HeroSelectionQueueEntry(event.getPlayer().getUniqueId(), memberMap);
                    HeroSelection heroSelection = new HeroSelection(event.getPlayer().getUniqueId(), queueEntry);
                    heroSelectionJoinService.leaderJoinHeroSelection(event.getPlayer(), heroSelection);
                }, 10).execute();
            }
        };
    }
}
