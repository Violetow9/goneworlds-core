package com.goneworlds.core.daemon.revive.entity;

import com.goneworlds.core.daemon.revive.area.ReviveArea;
import org.jetbrains.annotations.NotNull;

public interface ReviveEntitySpawner {
    @NotNull ReviveEntity spawn(@NotNull ReviveArea area);
}
