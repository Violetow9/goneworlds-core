package com.goneworlds.core.agora.hero.selection.leave;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public interface HeroSelectionLeaveService {
    void leaveHeroSelection(@NotNull Player player);

    void groupMemberLeaveHeroSelection(@NotNull Player player, @NotNull String memberName);
}
