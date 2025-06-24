package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.core.agora.hero.selection.HeroSelection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public interface HeroSelectionJoinService {
    void playerJoinHeroSelection(@NotNull Player player);

    void leaderJoinHeroSelection(@NotNull Player player, @NotNull HeroSelection heroSelection);
}
