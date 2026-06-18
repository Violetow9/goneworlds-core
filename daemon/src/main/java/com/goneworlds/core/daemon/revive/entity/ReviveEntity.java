package com.goneworlds.core.daemon.revive.entity;

import com.goneworlds.core.daemon.revive.area.ReviveArea;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public interface ReviveEntity {
    @NotNull UUID getId();

    @NotNull ReviveArea getArea();

    void remove();
}
