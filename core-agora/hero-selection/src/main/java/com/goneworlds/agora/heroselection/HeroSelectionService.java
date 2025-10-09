package com.goneworlds.agora.heroselection;

import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 09/10/2025
 */

public class HeroSelectionService {
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public HeroSelectionService(HeroSelectionRepository heroSelectionRepository) {
        this.heroSelectionRepository = heroSelectionRepository;
    }

    public @NotNull HeroSelection createHeroSelection(@NotNull Player player, @NotNull HeroSelectionQueueEntry queueEntry) {
        HeroSelection heroSelection = new HeroSelection(player.getUniqueId(), queueEntry);
        this.heroSelectionRepository.save(heroSelection);
        return heroSelection;
    }
}
