package com.goneworlds.core.agora.heroselection;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/25/25
 */

public interface HeroSelectionMessage {
    @NotNull Component getMessage(@NotNull Player player);
}
