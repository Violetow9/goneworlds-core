package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.core.agora.hero.HeroRepository;
import com.goneworlds.core.agora.hero.selection.*;
import com.goneworlds.core.agora.hero.selection.leave.HeroSelectionLeaveService;
import com.goneworlds.core.agora.hero.selection.select.SelectHeroPriority;
import com.goneworlds.core.agora.hero.selection.select.SelectHeroService;
import com.goneworlds.core.agora.queue.join.QueueJoinService;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.EnumMap;
import java.util.List;
import java.util.Random;
import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionJoinService {
    private final Plugin plugin;
    private final MenuService menuService;
    private final QueueJoinService queueJoinService;
    private final HeroRepository heroRepository;
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionLeaveService heroSelectionLeaveService;
    private final SelectHeroService selectHeroService;

    @Inject
    public HeroSelectionJoinService(
            Plugin plugin,
            MenuService menuService,
            QueueJoinService queueJoinService,
            HeroRepository heroRepository,
            HeroSelectionRepository heroSelectionRepository,
            HeroSelectionLeaveService heroSelectionLeaveService,
            SelectHeroService selectHeroService
    ) {
        this.plugin = plugin;
        this.menuService = menuService;
        this.queueJoinService = queueJoinService;
        this.heroRepository = heroRepository;
        this.heroSelectionRepository = heroSelectionRepository;
        this.heroSelectionLeaveService = heroSelectionLeaveService;
        this.selectHeroService = selectHeroService;
    }

    public void playerJoinHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        boolean isLeader = new Random().nextBoolean();
        if (!isLeader) {
            player.sendActionBar(Component.text("You must be the group leader to join the hero selection.", NamedTextColor.RED));
            return;
        }

        UUID playerId = player.getUniqueId();

        HeroSelectionQueueEntry queueEntry = new HeroSelectionQueueEntry(
                playerId,
                List.of(
                        new HeroSelectionQueueEntryMember(
                                playerId,
                                player.getName(),
                                2,
                                new EnumMap<>(SelectHeroPriority.class)
                        )
                )
        );
        HeroSelection heroSelection = new HeroSelection(
                playerId,
                queueEntry
        );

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
