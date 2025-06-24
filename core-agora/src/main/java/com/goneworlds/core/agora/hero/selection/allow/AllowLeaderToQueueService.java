package com.goneworlds.core.agora.hero.selection.allow;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/9/25
 */

public interface AllowLeaderToQueueService {
    void allowLeaderToQueue(@NotNull Player player);
}
