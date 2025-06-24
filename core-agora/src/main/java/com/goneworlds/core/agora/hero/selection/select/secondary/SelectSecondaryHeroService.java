package com.goneworlds.core.agora.hero.selection.select.secondary;

import com.goneworlds.core.agora.hero.Hero;
import com.goneworlds.core.agora.hero.selection.HeroSelection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public interface SelectSecondaryHeroService {
    void playerSelectSecondaryHero(@NotNull HeroSelection heroSelection, @NotNull Hero hero);

    void groupMemberSelectSecondaryHero(@NotNull Player player, @NotNull UUID memberId, @NotNull Hero hero);
}
