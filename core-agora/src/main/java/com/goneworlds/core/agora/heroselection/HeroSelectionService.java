package com.goneworlds.core.agora.heroselection;

import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 09/10/2025
 */

public class HeroSelectionService {
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public HeroSelectionService(HeroSelectionRepository heroSelectionRepository) {
        this.heroSelectionRepository = heroSelectionRepository;
    }

    public @NotNull HeroSelection createHeroSelection(@NotNull UUID playerId, @NotNull HeroSelectionQueueEntry queueEntry) {
        HeroSelection heroSelection = new HeroSelection(queueEntry);
        this.heroSelectionRepository.save(playerId, heroSelection);
        return heroSelection;
    }
}
