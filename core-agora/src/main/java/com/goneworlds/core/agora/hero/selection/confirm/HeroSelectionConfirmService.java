package com.goneworlds.core.agora.hero.selection.confirm;

import com.goneworlds.core.agora.hero.selection.HeroSelection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public interface HeroSelectionConfirmService {
    void playerConfirmHeroSelection(@NotNull HeroSelection heroSelection);

    void groupMemberConfirmHeroSelection(@NotNull Player player, @NotNull UUID memberId);
}
