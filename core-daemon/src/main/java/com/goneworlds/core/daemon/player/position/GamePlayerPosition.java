package com.goneworlds.core.daemon.player.position;

import io.papermc.paper.math.Position;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/26/25
 */

@SuppressWarnings("UnstableApiUsage")
public record GamePlayerPosition(
        @NotNull String world,
        @NotNull Position body,
        @NotNull Position head
) {
}
