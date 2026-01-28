package com.goneworlds.core.daemon.revive.area.scan;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public interface ReviveAreaScanEntityFilter {
    boolean shouldIncludeEntity(@NotNull UUID entityId);
}
