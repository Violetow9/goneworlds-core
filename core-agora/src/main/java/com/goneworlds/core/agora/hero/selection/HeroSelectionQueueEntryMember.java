package com.goneworlds.core.agora.hero.selection;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

@RequiredArgsConstructor
@Getter
@Setter
public class HeroSelectionQueueEntryMember {
    private final UUID id;
    private final String name;
    private final int row;
    private @Nullable String primaryHeroId;
    private @Nullable String secondaryHeroId;
    private @Nullable String tertiaryHeroId;

    public boolean hasPrimaryHero() {
        return this.primaryHeroId != null;
    }

    public boolean hasSecondaryHero() {
        return this.secondaryHeroId != null;
    }

    public boolean hasTertiaryHero() {
        return this.tertiaryHeroId != null;
    }

    public boolean isReady() {
        return this.hasPrimaryHero() && this.hasSecondaryHero();
    }
}
