package com.goneworlds.core.daemon.player;

import com.goneworlds.core.daemon.hero.Hero;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 4/1/25
 */

public record GamePlayer(
        @NotNull UUID id,
        @NotNull String name,
        @NotNull Component coloredDisplayName,
        @NotNull Component teamPrefixDisplayName,
        @NotNull GamePlayerEntity entity,
        @NotNull Hero hero
) {
}
