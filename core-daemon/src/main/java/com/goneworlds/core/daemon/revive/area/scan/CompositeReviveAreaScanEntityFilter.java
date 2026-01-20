package com.goneworlds.core.daemon.revive.area.scan;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
public class CompositeReviveAreaScanEntityFilter implements ReviveAreaScanEntityFilter {
    private final List<ReviveAreaScanEntityFilter> filters;

    @Override
    public boolean shouldIncludeEntity(@NotNull UUID entityId) {
        for (ReviveAreaScanEntityFilter filter : filters) {
            if (!filter.shouldIncludeEntity(entityId)) {
                return false;
            }
        }
        return true;
    }
}
